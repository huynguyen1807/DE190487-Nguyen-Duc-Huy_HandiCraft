# Build script for HandiCraft project
Write-Host "Building HandiCraft project..." -ForegroundColor Green

# Tạo thư mục build
$buildDir = "build"
$webInfClasses = "$buildDir/WEB-INF/classes"
$webInfLib = "$buildDir/WEB-INF/lib"

if (Test-Path $buildDir) {
    Remove-Item $buildDir -Recurse -Force
}

New-Item -ItemType Directory -Path $webInfClasses -Force | Out-Null
New-Item -ItemType Directory -Path $webInfLib -Force | Out-Null

# Copy web resources
Write-Host "Copying web resources..." -ForegroundColor Yellow
Copy-Item -Path "web\*" -Destination $buildDir -Recurse -Force

# Copy libraries
Write-Host "Copying libraries..." -ForegroundColor Yellow
Copy-Item -Path "lib\*.jar" -Destination $webInfLib -Force

# Compile Java source
Write-Host "Compiling Java sources..." -ForegroundColor Yellow
$javaFiles = Get-ChildItem -Path "src\java" -Filter "*.java" -Recurse
$sourceFiles = $javaFiles.FullName -join " "

# Tạo classpath từ tất cả các jar files trong lib và Tomcat
$tomcatHome = "C:\Program Files\Apache Software Foundation\Tomcat 10.1"
$tomcatLib = "$tomcatHome\lib"

$libJars = (Get-ChildItem -Path "lib" -Filter "*.jar").FullName
$tomcatJars = (Get-ChildItem -Path $tomcatLib -Filter "*.jar").FullName
$allJars = $libJars + $tomcatJars
$classpath = $allJars -join ";"

# Compile
javac -d $webInfClasses -cp $classpath -encoding UTF-8 $javaFiles.FullName

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful!" -ForegroundColor Green
    
    # Copy persistence.xml
    New-Item -ItemType Directory -Path "$webInfClasses/META-INF" -Force | Out-Null
    Copy-Item -Path "src\conf\persistence.xml" -Destination "$webInfClasses/META-INF/" -Force
    
    # Copy Hibernate persistence provider config
    New-Item -ItemType Directory -Path "$webInfClasses/META-INF/services" -Force | Out-Null
    Copy-Item -Path "src\conf\javax.persistence.spi.PersistenceProvider" -Destination "$webInfClasses/META-INF/services/" -Force -ErrorAction SilentlyContinue
    
    # Create WAR file
    Write-Host "Creating WAR file..." -ForegroundColor Yellow
    $warFile = "HandiCraft.war"
    
    Push-Location $buildDir
    jar -cvf "..\$warFile" *
    Pop-Location
    
    Write-Host "Build completed! WAR file created: $warFile" -ForegroundColor Green
    Write-Host "You can deploy this to Tomcat webapps folder" -ForegroundColor Cyan
} else {
    Write-Host "Compilation failed!" -ForegroundColor Red
}

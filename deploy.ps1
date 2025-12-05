# Deploy HandiCraft to Tomcat without compilation
Write-Host "Deploying HandiCraft to Tomcat..." -ForegroundColor Green

$tomcatHome = "C:\Program Files\Apache Software Foundation\Tomcat 10.1"
$webappsDir = "$tomcatHome\webapps"
$appName = "HandiCraft"
$deployPath = "$webappsDir\$appName"

# Xóa deployment cũ nếu có
if (Test-Path $deployPath) {
    Write-Host "Removing old deployment..." -ForegroundColor Yellow
    Remove-Item $deployPath -Recurse -Force
}

# Tạo thư mục deployment
Write-Host "Creating deployment structure..." -ForegroundColor Yellow
New-Item -ItemType Directory -Path $deployPath -Force | Out-Null
New-Item -ItemType Directory -Path "$deployPath\WEB-INF\classes" -Force | Out-Null
New-Item -ItemType Directory -Path "$deployPath\WEB-INF\lib" -Force | Out-Null

# Copy web resources
Write-Host "Copying web resources..." -ForegroundColor Yellow
$webContent = Get-ChildItem -Path "web" -Exclude "WEB-INF"
foreach ($item in $webContent) {
    Copy-Item -Path $item.FullName -Destination $deployPath -Recurse -Force
}

# Copy WEB-INF/web.xml
Copy-Item -Path "web\WEB-INF\web.xml" -Destination "$deployPath\WEB-INF\" -Force

# Copy libraries
Write-Host "Copying libraries..." -ForegroundColor Yellow
Copy-Item -Path "lib\*.jar" -Destination "$deployPath\WEB-INF\lib\" -Force

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "Deployment completed!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "`nNext steps:" -ForegroundColor Yellow
Write-Host "1. Compile Java files using NetBeans or IntelliJ IDEA" -ForegroundColor White
Write-Host "   OR download missing libraries:" -ForegroundColor White
Write-Host "   - google-api-services-youtube" -ForegroundColor Gray
Write-Host "`n2. Start Tomcat:" -ForegroundColor White
Write-Host "   Press Ctrl+Shift+P -> 'Tomcat: Start'" -ForegroundColor Gray
Write-Host "`n3. Access the app:" -ForegroundColor White
Write-Host "   http://localhost:8080/$appName" -ForegroundColor Cyan
Write-Host "`n========================================`n" -ForegroundColor Cyan

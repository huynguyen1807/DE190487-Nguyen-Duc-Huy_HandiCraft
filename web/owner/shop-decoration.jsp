<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession session1 = request.getSession();
    String avatarPath = (String) session1.getAttribute("avatarPath");
    String bannerPath = (String) session1.getAttribute("bannerPath");

    if (avatarPath == null) {
        avatarPath = "images/default-avatar.png";
    }

    if (bannerPath == null) {
        bannerPath = "images/default-banner.jpg";
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Trí Shop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/shop-decoration.css">
    <style>
        body {
    font-family: 'Segoe UI', sans-serif;
    background: #fdf6ec;
    margin: 0;
    padding: 0;
}

.container {
    display: flex;
    max-width: 1200px;
    margin: 40px auto;
    background: #fff;
    border-radius: 12px;
    overflow: hidden;
    box-shadow: 0 5px 15px rgba(0,0,0,0.1);
}

.left-section {
    flex: 1.5;
    padding: 40px;
    background: #fdf6ec;
}

.right-section {
    flex: 1;
    background: #fff;
}

.right-section img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

h2 {
    margin-bottom: 20px;
    color: #222;
}

.decor-form {
    display: flex;
    flex-direction: column;
}

.decor-form label {
    margin-top: 15px;
    margin-bottom: 5px;
    color: #333;
    font-weight: 500;
}

.avatar-label,
.banner-label {
    display: block;
    margin: 10px 0;
    cursor: pointer;
    border-radius: 10px;
    overflow: hidden;
    border: 2px dashed #ccc;
    display: flex;
    justify-content: center;
    align-items: center;
    transition: 0.3s;
}

.avatar-label {
    width: 150px;
    height: 150px;
}

.banner-label {
    width: 100%;
    height: 150px;
}

.avatar-label img,
.banner-label img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.avatar-label:hover, .banner-label:hover {
    border-color: #FFA000;
}

input[type="file"] {
    display: none;
}

button {
    margin-top: 20px;
    padding: 12px;
    background: #FFA000;
    color: white;
    border: none;
    border-radius: 8px;
    font-size: 15px;
    cursor: pointer;
    transition: 0.3s;
}

button:hover {
    background: #ff8f00;
}

.back-btn {
    text-decoration: none;
    margin-top: 15px;
    color: #FFA000;
    font-size: 14px;
    display: block;
}

.message {
    color: green;
    margin-top: 10px;
}

    </style>
</head>
<body>

<div class="container">

    <div class="left-section">
        <h2>Trang Trí Shop</h2>

        <form action="owners" method="post" enctype="multipart/form-data" class="decor-form">
            <input type="hidden" name="action" value="updateDecoration">

            <label for="avatarInput">Ảnh Avatar</label>
            <label class="avatar-label" for="avatarInput">
                <img id="avatarPreview" src="../<%=avatarPath%>" alt="Avatar">
            </label>
            <input type="file" id="avatarInput" name="avatar" accept="image/*" onchange="previewAvatar(event)">

            <label for="bannerInput">Ảnh Banner</label>
            <label class="banner-label" for="bannerInput">
                <img id="bannerPreview" src="../<%=bannerPath%>" alt="Banner">
            </label>
            <input type="file" id="bannerInput" name="banner" accept="image/*" onchange="previewBanner(event)">

            <button type="submit">Lưu Trang Trí</button>

            <p class="message"><%= request.getAttribute("message") != null ? request.getAttribute("message") : "" %></p>

            <a href="owners" class="back-btn">Quay lại Dashboard</a>
        </form>
    </div>

    <div class="right-section">
        <img src="${pageContext.request.contextPath}/images/img.jpg" alt="Decor">
    </div>

</div>

<script>
    function previewAvatar(event) {
        const reader = new FileReader();
        reader.onload = function(){
            document.getElementById('avatarPreview').src = reader.result;
        };
        reader.readAsDataURL(event.target.files[0]);
    }

    function previewBanner(event) {
        const reader = new FileReader();
        reader.onload = function(){
            document.getElementById('bannerPreview').src = reader.result;
        };
        reader.readAsDataURL(event.target.files[0]);
    }
</script>

</body>
</html>

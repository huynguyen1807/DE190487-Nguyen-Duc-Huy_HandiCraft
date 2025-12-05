<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Users" %>

<%
    Users user = (Users) request.getAttribute("user");
    String avatarPath = (String) request.getAttribute("avatarPath");
    if (avatarPath == null) {
        avatarPath = "images/default-avatar.png";
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Shop Profile</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/shop-profile.css">
    <style>
        body {
    font-family: 'Segoe UI', sans-serif;
    background: #fdf6ec; /* vàng nhạt */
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

.profile-form {
    display: flex;
    flex-direction: column;
}

.profile-form label {
    margin-top: 15px;
    margin-bottom: 5px;
    color: #333;
    font-weight: 500;
}

.profile-form input,
.profile-form textarea {
    padding: 12px;
    border-radius: 8px;
    border: 1px solid #ccc;
    background: #fff;
    font-size: 15px;
}

.profile-form textarea {
    resize: vertical;
    height: 80px;
}

.avatar-label {
    display: block;
    margin: 15px 0;
    cursor: pointer;
    width: 150px;
    height: 150px;
    border-radius: 50%;
    overflow: hidden;
    border: 2px dashed #ccc;
    display: flex;
    justify-content: center;
    align-items: center;
    transition: 0.3s;
}

.avatar-label img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.avatar-label:hover {
    border-color: #FFA000;
}

#avatarInput {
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
            <h2>Hồ Sơ Shop</h2>

            <form action="owners" method="post" enctype="multipart/form-data" class="profile-form">
                <input type="hidden" name="action" value="updateProfile">

                <label for="avatarInput">Ảnh Đại Diện</label>
                <label class="avatar-label" for="avatarInput">
                    <img id="avatarPreview" src="${pageContext.request.contextPath}/<%=avatarPath%>" alt="Avatar">
                </label>
                <input type="file" id="avatarInput" name="avatar" accept="image/*" onchange="previewImage(event)">

                <label>User Code</label>
                <input type="text" value="<%=user.getUserCode()%>" readonly>

                <label>ID Number</label>
                <input type="text" value="<%=user.getIDNumber()%>" readonly>

                <label>Role</label>
                <input type="text" value="<%=user.getRoleID().getRoleName()%>" readonly>

                <label>Rank</label>
                <input type="text" value="<%=user.getRankID() != null ? user.getRankID().getRankName() : "Chưa có"%>" readonly>

                <label>Tổng chi tiêu</label>
                <input type="text" value="<%=user.getUserTotalSpent()%>" readonly>

                <label>Username</label>
                <input type="text" name="username" value="<%=user.getUsername()%>">

                <label>Password</label>
                <input type="password" name="password" value="<%=user.getPassword()%>">

                <label>Email</label>
                <input type="email" name="email" value="<%=user.getEmail()%>">

                <label>Phone</label>
                <input type="text" name="phone" value="<%=user.getPhone()%>">

                <label>Address</label>
                <textarea name="address"><%=user.getAddress()%></textarea>

                <button type="submit">Cập nhật</button>

                <p class="message"><%= request.getAttribute("message") != null ? request.getAttribute("message") : "" %></p>

                <a href="owners" class="back-btn">Quay lại Dashboard</a>
            </form>
        </div>

        <div class="right-section">
            <img src="${pageContext.request.contextPath}/images/img.jpg" alt="Decor">
        </div>

    </div>

<script>
    function previewImage(event) {
        const reader = new FileReader();
        reader.onload = function(){
            document.getElementById('avatarPreview').src = reader.result;
        };
        reader.readAsDataURL(event.target.files[0]);
    }
</script>
</body>
</html>

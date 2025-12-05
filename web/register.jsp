<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng ký tài khoản</title>
    <link href="css/register.css" rel="stylesheet">
    <script src="js/register.js" defer></script>
</head>
<body>
    <div class="login-container">
        <h1>Đăng ký tài khoản</h1>

        <!-- Hiển thị lỗi nếu có -->
        <c:if test="${not empty errorMessage}">
            <p style="color: red; text-align: center;">${errorMessage}</p>
        </c:if>

        <form action="<%= request.getContextPath() %>/RegisterServlet" method="post" onsubmit="return validateForm()">
            <!-- Tên đăng nhập -->
            <input type="text" id="username" name="username" placeholder="Tên đăng nhập" required>
            <span class="error" id="username-error"></span>

            <!-- Mật khẩu -->
            <input type="password" id="password" name="password" placeholder="Mật khẩu" required>
            <span class="error" id="password-error"></span>

            <!-- CMND / CCCD -->
            <input type="text" id="idNumber" name="idNumber" placeholder="CMND/CCCD" required>
            <span class="error" id="idNumber-error"></span>

            <!-- Email -->
            <input type="email" id="email" name="email" placeholder="Email" required>
            <span class="error" id="email-error"></span>

            <!-- Số điện thoại -->
            <input type="text" id="phone" name="phone" placeholder="Số điện thoại" required>
            <span class="error" id="phone-error"></span>

            <!-- Địa chỉ -->
            <input type="text" id="address" name="address" placeholder="Địa chỉ">

            <!-- Chọn vai trò -->
            <select id="roleID" name="roleID" required>
                <option value="">-- Chọn vai trò --</option>
                <option value="1">Người dùng</option>
                <option value="2">Chủ cửa hàng</option>
            </select>
            <span class="error" id="role-error"></span>

            <!-- Nút đăng ký -->
            <button type="submit">Đăng ký</button>

            <!-- Chuyển hướng đăng nhập -->
            <p style="margin-top: 15px; text-align: center;">
                Bạn đã có tài khoản? 
                <a href="<%= request.getContextPath() %>/login.jsp">Đăng nhập ngay</a>
            </p>
        </form>
    </div>
</body>
</html>

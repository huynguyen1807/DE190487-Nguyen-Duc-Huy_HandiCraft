<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Đăng nhập - Google</title>

        <!-- FontAwesome & CSS -->
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
        <link href="css/login.css" rel="stylesheet">

        <!-- Google Identity Services SDK -->
        <script src="https://accounts.google.com/gsi/client" async defer></script>

        <!-- Gắn file JS xử lý Google Sign-In -->
        <script src="js/login.js"></script>

        <style>
            .role-options {
                margin: 15px 0;
                text-align: center;
            }
            .role-options label {
                margin: 0 10px;
                font-weight: bold;
                cursor: pointer;
            }
        </style>
    </head>
    <body>
        <div class="login-container">
            <h1>Đăng nhập hệ thống</h1>

            <!-- Form login truyền thống -->
            <form action="LoginController1" method="post">
                <% String remembered = (String) request.getAttribute("rememberedUsername");
                   if (remembered == null) remembered = ""; %>
                <input type="text" name="username" placeholder="Tên đăng nhập" value="<%= remembered %>" required>
                <input type="password" name="password" placeholder="Mật khẩu" required>

                <!-- Checkbox Remember Me -->
                <label style="display: flex; align-items: center; gap: 5px; margin-bottom: 10px;">
                    <input type="checkbox" name="rememberMe"> Ghi nhớ đăng nhập
                </label>

                <button type="submit">Đăng nhập</button>
                <p style="margin-top: 15px; text-align: center;">
                    Chưa có tài khoản?
                    <a href="<%= request.getContextPath() %>/RegisterServlet">Đăng ký ngay</a>
                </p>
            </form>

            <hr>

            <!-- ✅ BỔ SUNG: Chọn vai trò khi đăng nhập bằng Google -->
            <div class="role-options">
                <p><strong>Bạn là:</strong></p>
                <label>
                    <input type="radio" name="role" value="user" checked> Người dùng
                </label>
                <label>
                    <input type="radio" name="role" value="store"> Người bán hàng
                </label>
            </div>

            <!-- Nút đăng nhập bằng Google -->
            <div id="g_id_onload"
                 data-client_id="183083485534-i6uc4l59spuscbbb1gk6ndq6r1jtjirs.apps.googleusercontent.com"
                 data-callback="handleGoogleCredentialResponse"
                 data-auto_prompt="false">
            </div>

            <div class="g_id_signin"
                 data-type="standard"
                 data-size="large"
                 data-theme="outline"
                 data-text="sign_in_with"
                 data-shape="rectangular"
                 data-logo_alignment="left">
            </div>
        </div>
    </body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Users" %>
<%@ page session="true" %>
<%@ page import="service.OrderService" %>
<%@ page import="service.IOrderService" %>
<%@ page import="model.Orders" %>
<%@ page import="java.util.List" %>

<%
    Users currentUser = (Users) session.getAttribute("UserLogin");
    if (currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    IOrderService orderService = new OrderService();
    List<Orders> orderList = orderService.getOrdersByUserID(currentUser.getUserID());
%>

<!DOCTYPE html>
<html>
    <head>
        <title>HandiCraft - User Dashboard</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/user-dashboard.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" />
    </head>
    <body>

        <!-- HEADER -->

        <%@ include file="../header.jsp" %>

        <!-- Breadcrumb -->
        <div class="breadcrumb">
            <a href="index.jsp">Trang chủ</a> &raquo; Tài khoản của tôi
        </div>

        <!-- Dashboard -->
        <div class="dashboard-container">
            <!-- Sidebar -->
            <div class="dashboard-sidebar">
                <a class="sidebar-item active"><i class="fa fa-user"></i> Thông tin cá nhân</a>
                <a href="${pageContext.request.contextPath}/UserServlet?action=orders" class="sidebar-item"><i class="fa fa-box"></i> Đơn hàng</a>
                <a href="${pageContext.request.contextPath}/cart" class="sidebar-item"><i class="fa fa-cart-plus"></i> Giỏ Hàng</a>
                <a href="${pageContext.request.contextPath}/UserServlet?action=rank" class="sidebar-item"><i class="fa fa-heart"></i> Rank</a>
                <a href="${pageContext.request.contextPath}/UserServlet?action=wishlist" class="sidebar-item "><i class="fa fa-heart"></i> My Wishlist</a>
            </div>

            <!-- Main Content -->
            <div class="dashboard-main">
                <!-- Header -->
                <div class="dashboard-header">
                    <h1>Xin chào, <%= currentUser.getUsername()%>!</h1>
                    <p>Quản lý tài khoản của bạn tại đây.</p>
                </div>

                <!-- Profile Section -->
                <div class="dashboard-section" id="profile">
                    <div class="section-title">Thông tin cá nhân</div>
                    <div class="profile-header">
                        <div class="profile-avatar"><%= currentUser.getUsername().charAt(0)%></div>
                        <div class="profile-info">
                            <h2><%= currentUser.getUsername()%></h2>
                            <p><%= currentUser.getEmail()%></p>
                        </div>
                    </div>

                    <div class="profile-details">
                        <div class="detail-item">
                            <div class="detail-label">UserName:</div>
                            <div class="detail-value"><%= currentUser.getUsername()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">Password:</div>
                            <div class="detail-value"><%= currentUser.getPassword()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">ID Number:</div>
                            <div class="detail-value"><%= currentUser.getIDNumber()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">Email:</div>
                            <div class="detail-value"><%= currentUser.getEmail()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">Số điện thoại:</div>
                            <div class="detail-value"><%= currentUser.getPhone()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">Địa chỉ:</div>
                            <div class="detail-value"><%= currentUser.getAddress()%></div>
                        </div>
                    </div>

                    <form action="UpdateUserServlet" method="post" class="edit-form">
                        <input type="hidden" name="userID" value="<%= currentUser.getUserID()%>">
                        <div class="form-group"><label>Username:</label><input type="text" name="username" value="<%= currentUser.getUsername()%>" required></div>
                        <div class="form-group"><label>Password:</label><input type="password" name="password" value="<%= currentUser.getPassword()%>" required></div>
                        <div class="form-group"><label>ID Number:</label><input type="text" name="idNumber" value="<%= currentUser.getIDNumber()%>" required></div>
                        <div class="form-group"><label>Email:</label><input type="email" name="email" value="<%= currentUser.getEmail()%>" required></div>
                        <div class="form-group"><label>Phone:</label><input type="text" name="phone" value="<%= currentUser.getPhone()%>" required></div>
                        <div class="form-group"><label>Address:</label><input type="text" name="address" value="<%= currentUser.getAddress()%>" required></div>
                        <button type="submit" class="save-btn">Lưu thay đổi</button>
                    </form>
                </div>

                <!-- Orders Section -->
            </div>
        </div>

        <!-- Footer -->
        <footer class="footer">
            <div class="footer-top">
                <div class="footer-section">
                    <h4>About HandiCraft</h4>
                    <p style="color:#f7f3e8;font-size:15px;line-height:1.7;margin-bottom:18px;">
                        HandiCraft is a platform connecting the community who loves handmade, creativity, and uniqueness. We bring quality, meaningful handmade products that inspire creativity to everyone.        </p>
                    <div class="social-icons">
                        <a href="#"><i class="fab fa-facebook-f"></i></a>
                        <a href="#"><i class="fab fa-instagram"></i></a>
                        <a href="#"><i class="fab fa-tiktok"></i></a>
                        <a href="#"><i class="fab fa-youtube"></i></a>
                    </div>
                </div>
                <div class="footer-section">
                    <h4>Customer Support</h4>
                    <ul>
                        <li><a href="#">Contact</a></li>
                        <li><a href="#">Return Policy</a></li>
                        <li><a href="#">Privacy Policy</a></li>
                        <li><a href="#">FAQ</a></li>
                        <li><a href="#">Shopping Guide</a></li>
                    </ul>
                </div>
                <div class="footer-section">
                    <h4>Popular Categories</h4>

                    <ul>
                        <li><a href="#">Handmade Decorations</a></li>
                        <li><a href="#">Handmade Fashion</a></li>
                        <li><a href="#">Handmade Household Items</a></li>
                        <li><a href="#">Handmade Toys</a></li>
                        <li><a href="#">Unique Gifts</a></li>
                    </ul>
                </div>
                <div class="footer-section">
                    <div class="footer-apps">
                        <a href="#"><img src="https://upload.wikimedia.org/wikipedia/commons/9/91/Download_on_the_App_Store_RGB_blk.svg" alt="App Store" class="store-btn"></a>
                        <a href="#"><img src="https://upload.wikimedia.org/wikipedia/commons/7/78/Google_Play_Store_badge_EN.svg" alt="Play Store" class="store-btn"></a>
                    </div>
                </div>
            </div>
            <div class="footer-bottom">
                <div class="footer-bottom-content">
                    <span>© 2025 HandiCraft. All rights reserved.</span>
                    <span class="footer-links">
                        <a href="#">Privacy Policy</a> | <a href="#">Terms of Use</a>
                    </span>
                </div>
                <div class="footer-contact">
                    <span><i class="fa fa-map-marker-alt"></i> 123 Handmade Street, Creativity District, Da Nang City</span>
                    <span><i class="fa fa-phone"></i> 0123 456 789</span>
                    <span><i class="fa fa-envelope"></i> support@handicraft.vn</span>
                </div>
            </div>
        </footer>
    </body>
</html>

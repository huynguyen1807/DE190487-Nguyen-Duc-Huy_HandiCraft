<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Users" %>
<%@ page import="model.Rank" %>
<%
    Users currentUser = (Users) session.getAttribute("UserLogin");
    if (currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    Rank rank = currentUser.getRankID();
%>

<!DOCTYPE html>
<html>
    <head>
        <title>HandiCraft - Rank</title>
        <link rel="stylesheet" href="css/orders.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" />
    </head>
    <body>

        <!-- ==== HEADER ==== -->
        
        <%@ include file="../header.jsp" %>


        <!-- ==== Breadcrumb ==== -->
        <div class="breadcrumb">
            <a href="index.jsp">Trang chủ</a> &raquo; Rank của bạn
        </div>

        <!-- ==== Dashboard ==== -->
        <div class="dashboard-container">
            <div class="dashboard-sidebar">
                <a href="UserServlet" class="sidebar-item"><i class="fa fa-user"></i> Thông tin cá nhân</a>
                <a href="UserServlet?action=orders" class="sidebar-item"><i class="fa fa-box"></i> Đơn hàng</a>
                <a href="CartServlet" class="sidebar-item"><i class="fa fa-cart-plus"></i> Giỏ Hàng</a>
                <a class="sidebar-item active"><i class="fa fa-heart"></i> Rank</a>
                <a href="${pageContext.request.contextPath}/UserServlet?action=wishlist" class="sidebar-item"><i class="fa fa-heart"></i> My Wishlist</a>
            </div>

            <div class="dashboard-main">
                <div class="dashboard-header">
                    <h1>Rank của bạn</h1>
                </div>

                <div class="dashboard-section">
                    <% if (rank != null) {%>
                    <div class="profile-details">
                        <div class="detail-item">
                            <div class="detail-label">Total Spend:</div>
                            <div class="detail-value"><%= currentUser.getUserTotalSpent()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">Tên Rank:</div>
                            <div class="detail-value"><%= rank.getRankName()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">Lợi ích:</div>
                            <div class="detail-value"><%= rank.getBenefits()%></div>
                        </div>
                        <div class="detail-item">
                            <div class="detail-label">Chi tiêu tối thiểu:</div>
                            <div class="detail-value"><%= rank.getMinSpending()%>₫</div>
                        </div>
                    </div>
                    <% } else { %>
                    <p>Bạn hiện chưa có Rank.</p>
                    <% }%>
                </div>
            </div>
        </div>

        <!-- ==== FOOTER ==== -->
        <footer class="footer">
            <div class="footer-top">
                <div class="footer-section">
                    <h4>About HandiCraft</h4>
                    <p style="color:#f7f3e8;font-size:15px;line-height:1.7;margin-bottom:18px;">
                        HandiCraft is a platform connecting the community who loves handmade, creativity, and uniqueness.
                    </p>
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
                    <span class="footer-links"><a href="#">Privacy Policy</a> | <a href="#">Terms of Use</a></span>
                </div>
                <div class="footer-contact">
                    <span><i class="fa fa-map-marker-alt"></i> 123 Handmade Street, Da Nang City</span>
                    <span><i class="fa fa-phone"></i> 0123 456 789</span>
                    <span><i class="fa fa-envelope"></i> support@handicraft.vn</span>
                </div>
            </div>
        </footer>
    </body>
</html>

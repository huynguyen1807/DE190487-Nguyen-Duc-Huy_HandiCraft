<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="vi">

    <head>
        <meta charset="UTF-8">
        <title>Store Owner Dashboard</title>
        <link rel="stylesheet" href="css/style.css">
    </head>

    <body>
        <div class="container">
            <aside class="sidebar">
                <div class="menu-group">
                    <h2 class="menu-toggle">Quản Lý Đơn Hàng</h2>
                    <ul class="menu-list">
                        <li><a href="OwnerOrderServlet">Tất cả</a></li>
                        <li>Đơn Trả hàng/Hoàn tiền hoặc Đơn hủy</li>
                    </ul>
                </div>

                <div class="menu-group">
                    <h2 class="menu-toggle">Quản Lý Sản Phẩm</h2>
                    <ul class="menu-list">
                        <li><a href="ProductOwnerServlet?action=list">Tất Cả Sản Phẩm</a></li>
                        <li><a href="ProductOwnerServlet?action=create">Thêm Sản Phẩm</a></li>
                    </ul>
                </div>

                <div class="menu-group">
                    <h2 class="menu-toggle">Chăm sóc khách hàng</h2>
                    <ul class="menu-list">
                        <li><a href="${pageContext.request.contextPath}/OwnerChatServlet">Quản lý Chat</a></li>
                        <li>Quản lý Đánh Giá</li>
                    </ul>
                </div>
                <div class="menu-group">
                    <h2 class="menu-toggle">Tài Chính</h2>
                    <ul class="menu-list">
                        <li>Doanh Thu</li>
                        <li>Số dư TK Shopee</li>
                        <li>Tài Khoản Ngân Hàng</li>
                    </ul>
                </div>
                <div class="menu-group">
                    <h2 class="menu-toggle">Dữ Liệu</h2>
                    <ul class="menu-list">
                        <li>Phân Tích Bán Hàng</li>
                        <li>Hiệu Quả Hoạt Động</li>
                    </ul>
                </div>
                <div class="menu-group">
                    <h2 class="menu-toggle">Quản Lý Shop</h2>
                    <ul class="menu-list">
                        <li><a href="owners?action=profile">Hồ Sơ Shop</a></li>
                        <li><a href="owners?action=decoration">Trang Trí Shop</a></li>

                    </ul>
                </div>
            </aside>


            <main class="main-content">
                <div style="text-align: right; margin: 10px;">
                    <form action="LogoutServlet" method="get" style="display: inline;">
                        <button type="submit" class="btn btn-danger">Log out</button>
                    </form>
                </div>
                <div class="dashboard-container">
                    <div class="top-section">
                        <div class="todo-list card">
                            <h3>Danh sách cần làm</h3>
                            <div class="todo-items">
                                <div class="item">
                                    <span class="count">${pendingCount}</span>
                                    <p>Chờ Lấy Hàng</p>
                                </div>
                                <div class="item">
                                    <span class="count">${processedCount}</span>
                                    <p>Đã Xử Lý</p>
                                </div>
                                <div class="item">
                                    <span class="count">${cancelledCount}</span>
                                    <p>Đơn Trả hàng/Hoàn tiền/Hủy</p>
                                </div>
                            </div>
                        </div>
                        <div class="performance card">
                            <h3>Hiệu quả bán hàng</h3>
                            <p><a href="#">Xuất sắc</a></p>
                            <span style="color:#27ae60;font-weight:500;">Tất cả chỉ số đều tốt!</span>
                        </div>
                    </div>

                    <div class="analytics card">
                        <div class="header">
                            <h3>Phân Tích Bán Hàng</h3>
                            <a href="#">Xem thêm</a>
                        </div>
                        <small style="color:#888;">Hôm nay 00:00 GMT+7 09:00 (Dữ liệu thay đổi so với hôm qua)</small>
                        <div class="analytics-grid">
                            <div class="metric">
                                <p>Doanh số</p>
                                <strong>₫0</strong>
                                <span>−0,00%</span>
                            </div>
                            <div class="metric">
                                <p>Lượt truy cập</p>
                                <strong>0</strong>
                                <span>−0,00%</span>
                            </div>
                            <div class="metric">
                                <p>Lượt xem sản phẩm</p>
                                <strong>0</strong>
                                <span>−0,00%</span>
                            </div>
                            <div class="metric">
                                <p>Đơn hàng</p>
                                <strong>0</strong>
                                <span>−0,00%</span>
                            </div>
                            <div class="metric">
                                <p>Tỉ lệ chuyển đổi</p>
                                <strong>0,00%</strong>
                                <span>−0,00%</span>
                            </div>
                        </div>
                    </div>

                    <div class="bottom-section">
                        <div class="ad card">
                            <div class="header">
                                <h3>Quảng cáo</h3>
                                <a href="#">Xem thêm</a>
                            </div>
                            <div class="ad-placeholder">
                                <div class="ad-title">
                                    Bạn xứng đáng sở hữu một sản phẩm duy nhất!
                                </div>
                                <div class="ad-highlight">
                                    Hãy <span class="ad-cart">thêm vào giỏ hàng</span> ngay hôm nay để trở thành người duy nhất sở hữu món đồ handmade này.
                                </div>
                                <div class="ad-desc">
                                    <i class="fa fa-star ad-star"></i>
                                    Một trong những yếu tố nổi bật của sản phẩm handmade chính là <b>tính độc bản</b>. Khách hàng luôn tìm kiếm những món đồ mà không ai khác có. Lời kêu gọi hành động nhấn mạnh sự độc đáo và khuyến khích khách hàng mua ngay trước khi sản phẩm hết.
                                </div>
                            </div>
                        </div>
                        <div class="news card">
                            <div class="header">
                                <h3>Tin Nổi Bật</h3>
                                <a href="#">Xem thêm</a>
                            </div>
                            <div class="news-content">
                                <video controls style="width:100%;border-radius:6px;margin-bottom:10px;">
                                    <source src="https://cdn.pixabay.com/video/2020/07/24/45455-443133824_tiny.mp4" type="video/mp4">
                                    Trình duyệt của bạn không hỗ trợ video.
                                </video>
                                <h4 style="color:#a14e1e;">ĐẸP PROFILE – TĂNG UY TÍN? TÌM HIỂU NGAY</h4>
                                <p>Shop cần TĂNG lượng người theo dõi NHANH CHÓNG và AN TOÀN... </p>
                            </div>
                        </div>
                    </div>
                </div>
            </main>
        </div>

        <script src="js/main.js"></script>
        <script>
            const homeUrl = '${pageContext.request.contextPath}/owner.jsp';

            window.history.replaceState(null, null, homeUrl);
            window.history.pushState(null, null, window.location.href);

            window.onpopstate = function () {
                window.location.href = homeUrl;
            };
        </script>
    </body>

</html>
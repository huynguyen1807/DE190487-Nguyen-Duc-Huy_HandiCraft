<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<html>
    <head>
        <title>My Wishlist</title>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css"/>
        <link rel="stylesheet" href="css/user-dashboard.css"/>
        <style>
            .product-grid {
                display: grid;
                grid-template-columns: repeat(4, 1fr);
                gap: 20px;
            }
            .product-card {
                border: 1px solid #ddd;
                padding: 10px;
                text-align: center;
                position: relative;
            }
            .product-card img {
                max-width: 100%;
                height: auto;
            }
            .wishlist-heart {
                position: absolute;
                top: 10px;
                right: 10px;
                color: #ccc;
                font-size: 20px;
                z-index: 1;
            }
            .wishlist-heart.active {
                color: red;
            }
            .pagination {
                margin-top: 20px;
                text-align: center;
            }
            .pagination a {
                margin: 0 5px;
                padding: 5px 10px;
                border: 1px solid #aaa;
                color: black;
                text-decoration: none;
            }
            .pagination a.active {
                font-weight: bold;
                background-color: #ddd;
            }
        </style>
    </head>
    <body>

        <%@ include file="../header.jsp" %>
        <div class="dashboard-container">
            <div class="dashboard-sidebar">
                <a class="sidebar-item active"><i class="fa fa-user"></i> Thông tin cá nhân</a>
                <a href="${pageContext.request.contextPath}/UserServlet?action=orders" class="sidebar-item"><i class="fa fa-box"></i> Đơn hàng</a>
                <a href="${pageContext.request.contextPath}/cart" class="sidebar-item"><i class="fa fa-cart-plus"></i> Giỏ Hàng</a>
                <a href="${pageContext.request.contextPath}/UserServlet?action=rank" class="sidebar-item"><i class="fa fa-heart"></i> Rank</a>
                <a href="${pageContext.request.contextPath}/UserServlet?action=wishlist" class="sidebar-item"><i class="fa fa-heart"></i> My Wishlist</a>
            </div>

            <div class="dashboard-main">
                <h2>My Wishlist</h2>

                <c:if test="${empty wishlist}">
                    <p>Your wishlist is empty.</p>
                </c:if>

                <c:if test="${not empty wishlist}">
                    <div class="product-grid">
                        <c:forEach var="product" items="${wishlist}">
                            <div class="product-card">
                                <form action="WishlistServlet" method="post">
                                    <input type="hidden" name="productId" value="${product.productID}"/>
                                    <button type="submit" name="action" value="remove"
                                            class="wishlist-heart active" title="Remove from wishlist">
                                        <i class="fas fa-heart"></i>
                                    </button>
                                </form>

                                <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                                    <img src="${product.thunbnailImg}" alt="${product.name}" class="img-fluid" />
                                </a>
                                <div>
                                    <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                                        <strong>${product.name}</strong>
                                    </a>
                                </div>
                                <div>$ ${product.productDetailList[0].price}</div>
                                <div>
                                    <form action="CartServlet" method="post">
                                        <input type="hidden" name="productId" value="${product.productID}"/>
                                        <input type="hidden" name="detailId" value="${product.productDetailList[0].productDetailID}"/>
                                    </form>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <!-- Pagination -->
                    <div class="pagination">
                        <c:forEach var="i" begin="1" end="${totalPages}">
                            <a href="UserServlet?action=wishlist&page=${i}" class="${i == currentPage ? 'active' : ''}">${i}</a>
                        </c:forEach>
                    </div>
                </c:if>
            </div>
        </div>

        <%@ include file="../footer.jsp" %>
    </body>
</html>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Handmade Product Listing</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>

            .pagination-links {
                padding: 10px;
                margin-top: 20px;
                text-align: center;
            }
            .pagination-links a, .pagination-links span {
                color: #212529 !important;
                text-decoration: none;
                margin: 0 4px;
                font-weight: bold;
            }
            .pagination-links .current-page {
                background: #0d6efd;
                color: #fff !important;
                border-radius: 4px;
                padding: 2px 8px;
            }

            .product-card img {
                height: 200px;
                object-fit: cover;
            }
            .sidebar {
                position: sticky;
                top: 0;
                /* Added min-height for better visual if content is short */
                min-height: calc(100vh - 56px); /* Adjust 56px for navbar height if present */
            }
            .filter-title {
                font-weight: bold;
                margin-top: 20px;
            }
            .product-name {
                font-size: 16px; /* Slightly larger for names */
                font-weight: bold;
                margin-bottom: 0.5rem;
            }
            .description-text {
                font-size: 13px;
                color: #6c757d; /* Muted color for description */
                margin-bottom: 0.5rem;
                max-height: 40px; /* Limit height to prevent long descriptions from pushing elements */
                overflow: hidden;
                text-overflow: ellipsis;
                white-space: nowrap; /* Keep it on a single line with ellipsis */
            }
            .price {
                font-weight: bold;
                color: #dc3545; /* Red color for price */
                font-size: 18px;
                margin-bottom: 0.5rem;
            }
            .quantity-text {
                font-size: 14px;
                color: #28a745; /* Green color for quantity */
            }
            /* Style for the category label, inspired by image */
            .category-label {
                font-size: 12px;
                color: #6c757d; /* Muted text */
                text-transform: uppercase;
                margin-bottom: 0.2rem;
                display: block; /* Ensure it takes full width */
            }
            .wishlist-container {
                position: relative;
            }
            .chat-btn {
                position: fixed;
                bottom: 30px;
                left: 30px;
                background-color: #007bff;
                color: white;
                padding: 14px 20px;
                border-radius: 30px;
                text-decoration: none;
                font-weight: bold;
                box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
                transition: background-color 0.3s ease;
                z-index: 1000;
            }

            .chat-btn:hover {
                background-color: #0056b3;
            }
            /* Default heart button styling */
            .wishlist-heart {
                position: absolute;
                top: 10px;
                right: 10px;
                font-size: 20px;
                color: #ccc;
                border: 1px solid #ccc;
                border-radius: 50%;
                width: 36px;
                height: 36px;
                display: flex;
                align-items: center;
                justify-content: center;
                background-color: white;
                cursor: pointer;
                transition: all 0.3s ease;
                z-index: 2;
            }

            /* Hover effect */
            .wishlist-heart:hover {
                background-color: #f8d7da;
                border-color: red;
                color: red;
            }

            /* Active (wishlisted) state */
            .wishlist-heart.active {
                color: red;
                border: 1px solid red;
                background-color: #ffe6e6;
            }
        </style>
    </head>
    <body>

        <%@ include file="../header.jsp" %>
        <div class="container-fluid">
            <div class="row">
                <div class="col-md-3 p-3 bg-light sidebar">
                    <h5>Refine By</h5>

                    <form method="get" id="filterForm">
                        <div class="filter-title">Category</div>

                        <!-- Add 'All Categories' as unselect -->
                        <div class="form-check">
                            <input class="form-check-input" type="radio" name="category" value=""
                                   ${empty param.category ? 'checked' : ''}
                                   onchange="document.getElementById('filterForm').submit();">
                            <label class="form-check-label">All Categories</label>
                        </div>

                        <!-- Dynamically loaded categories -->
                        <c:forEach var="cat" items="${categoryCounts}">
                            <div class="form-check">
                                <input class="form-check-input" type="radio" name="category" value="${cat[0]}"
                                       ${param.category == cat[0] ? 'checked' : ''}
                                       onchange="document.getElementById('filterForm').submit();">
                                <label class="form-check-label">${cat[0]} (${cat[1]})</label>
                            </div>
                        </c:forEach>

                        <!-- Preserve other filters -->
                        <input type="hidden" name="color" value="${param.color}" />
                        <input type="hidden" name="size" value="${param.size}" />
                        <input type="hidden" name="sort" value="${param.sort}" />
                    </form>

                    <!-- Color filter -->
                    <div class="filter-title">Color</div>
                    <div class="d-flex flex-wrap gap-2">
                        <c:forEach var="color" items="${colors}">
                            <c:choose>

                                <c:when test="${param.color == color}">
                                    <a href="Products?category=${param.category}&size=${param.size}&sort=${param.sort}"
                                       class="rounded-circle border border-dark"
                                       style="background-color: ${color};
                                       width: 24px;
                                       height: 24px;
                                       display: inline-block;"
                                       title="Remove ${color}">
                                    </a>
                                </c:when>


                                <c:otherwise>
                                    <a href="Products?category=${param.category}&size=${param.size}&sort=${param.sort}&color=${color}"
                                       class="rounded-circle border"
                                       style="background-color: ${color};
                                       width: 24px;
                                       height: 24px;
                                       display: inline-block;"
                                       title="${color}">
                                    </a>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </div>

                    <!-- Size filter -->
                    <div class="filter-title">Size & Fit</div>
                    <div class="d-flex flex-wrap gap-2">
                        <c:forEach var="row" items="${sizes}">
                            <c:set var="size" value="${row[0]}" />

                            <c:choose>

                                <c:when test="${param.size == size}">
                                    <a href="Products?category=${param.category}&color=${param.color}&sort=${param.sort}"
                                       class="btn btn-dark btn-sm">
                                        ${size} 
                                    </a>
                                </c:when>

                                <c:otherwise>
                                    <a href="Products?category=${param.category}&color=${param.color}&sort=${param.sort}&size=${size}"
                                       class="btn btn-outline-secondary btn-sm">
                                        ${size} 
                                    </a>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </div>
                    </form>

                </div>

                <div class="col-md-9 p-3"> 
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <div>
                            <b>${totalProducts}</b> items found
                        </div>
                        <form method="get" class="d-flex align-items-center">
                            <label for="sort" class="me-2 mb-0">Sort by:</label>
                            <select name="sort" id="sort" onchange="this.form.submit()">
                                <option value="default" ${sortParam == 'default' ? 'selected' : ''}>Default</option>
                                <option value="price_asc" ${sortParam == 'price_asc' ? 'selected' : ''}>Price: Low to High</option>
                                <option value="price_desc" ${sortParam == 'price_desc' ? 'selected' : ''}>Price: High to Low</option>
                                <option value="name_asc" ${sortParam == 'name_asc' ? 'selected' : ''}>Name: A-Z</option>
                                <option value="name_desc" ${sortParam == 'name_desc' ? 'selected' : ''}>Name: Z-A</option>
                            </select>
                        </form>
                    </div>

                    <div class="row row-cols-1 row-cols-sm-2 row-cols-md-4 g-4">
                        <c:forEach var="product" items="${listProducts}">
                            <c:set var="isWishlisted" value="false" />
                            <c:forEach var="p" items="${wishlistedProductIds}">
                                <c:if test="${p.productID == product.productID}">
                                    <c:set var="isWishlisted" value="true" />
                                </c:if>
                            </c:forEach>
                            <div class="col">
                                <div class="card h-100 product-card">

                                    <c:if test="${not empty product.productDetailList}">
                                        <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                                            <img src="${product.thunbnailImg}" class="card-img-top" alt="${product.name}">
                                        </a>
                                        <form action="WishlistServlet" method="post">
                                            <input type="hidden" name="productId" value="${product.productID}" />
                                            <button type="submit"
                                                    name="action"
                                                    value="${isWishlisted ? 'remove' : 'add'}"
                                                    class="wishlist-heart btn p-0 border-0 bg-transparent ${isWishlisted ? 'active' : ''}"
                                                    title="${isWishlisted ? 'Remove from wishlist' : 'Add to wishlist'}">
                                                <i class="fas fa-heart"></i>
                                            </button>
                                        </form>
                                    </c:if>

                                    <div class="card-body">
                                        <h5 class="product-name">
                                            <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                                                ${product.name}
                                            </a>
                                        </h5>

                                        <p class="description-text">${product.descriptionSummary}</p>

                                        <c:if test="${not empty product.productDetailList}">
                                            <p class="price">
                                                ${product.productDetailList[0].price} $
                                            </p>
                                            <p class="quantity-text">
                                                Stock: ${product.productDetailList[0].stock}
                                            </p>
                                        </c:if>
                                        <div class="d-flex">
                                            <a href="${pageContext.request.contextPath}/chatWithShop?receiverID=${product.userCode.userID}"
                                               class="btn btn-sm btn-outline-success">
                                                Chat with Shop
                                            </a>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>

                    <div class="pagination-links">
                        <c:if test="${currentPage > 1}">
                            <a href="${pageContext.request.contextPath}/Products?page=${currentPage - 1}&sort=${sortParam}">Previous</a>
                        </c:if>
                        <c:forEach var="i" begin="1" end="${totalPages}">
                            <c:choose>
                                <c:when test="${currentPage == i}">
                                    <span class="current-page">${i}</span>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageContext.request.contextPath}/Products?page=${i}&sort=${sortParam}">${i}</a>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                        <c:if test="${currentPage < totalPages}">
                            <a href="${pageContext.request.contextPath}/Products?page=${currentPage + 1}&sort=${sortParam}">Next</a>
                        </c:if>
                    </div>
                </div>



            </div>
        </div>
        <div class="modal fade" id="addToCartModal" tabindex="-1" aria-labelledby="addToCartModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="addToCartModalLabel">Add to Cart</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <form action="${pageContext.request.contextPath}/CartServlet" method="post">
                        <div class="modal-body">
                            <input type="hidden" name="productId" id="modalProductId" value="" />

                            <div class="mb-3">
                                <label for="sizeSelect" class="form-label">Size</label>
                                <select class="form-select" id="sizeSelect" name="size" required>
                                    <option value="" selected disabled>Select size</option>
                                    <!-- Options will be populated by JavaScript -->
                                </select>
                            </div>

                            <div class="mb-3">
                                <label for="colorSelect" class="form-label">Color</label>
                                <select class="form-select" id="colorSelect" name="color" required>
                                    <option value="" selected disabled>Select color</option>
                                    <!-- Options will be populated by JavaScript -->
                                </select>
                            </div>

                            <div class="mb-3">
                                <label for="quantityInput" class="form-label">Quantity</label>
                                <input type="number" class="form-control" id="quantityInput" name="quantity" 
                                       min="1" value="1" required>
                                <small id="stockInfo" class="text-muted"></small>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                            <button type="submit" class="btn btn-primary">Add to Cart</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>          
        <div>
            <a href="chat" class="chat-btn">Chat with AI</a>
        </div> 

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

        <%@ include file="../footer.jsp" %>
    </body>
</html>
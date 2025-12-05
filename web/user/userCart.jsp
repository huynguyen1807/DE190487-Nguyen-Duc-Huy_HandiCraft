<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Your Shopping Cart</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>
            :root {
                --orange-primary: #FF7F50; /* Coral orange */
                --orange-light: #FFA07A; /* Light salmon */
                --orange-dark: #E9967A; /* Dark salmon */
                --beige-light: #F5F5DC; /* Light beige */
                --beige-dark: #D2B48C; /* Tan */
                --text-dark: #333;
                --text-light: #555;
            }

            body {
                font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                background-color: var(--beige-light);
                color: var(--text-dark);
                margin: 0;
                padding: 0;
            }

            .navbar-custom {
                background-color: var(--orange-primary);
            }

            .cart-container {
                max-width: 1200px;
                margin: 30px auto;
                padding: 20px;
                background-color: white;
                border-radius: 10px;
                box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            }

            .cart-header {
                color: var(--orange-primary);
                border-bottom: 2px solid var(--orange-dark);
                padding-bottom: 10px;
                margin-bottom: 20px;
            }

            .cart-table {
                width: 100%;
                border-collapse: separate;
                border-spacing: 0;
            }

            .cart-table th {
                background-color: var(--orange-primary);
                color: white;
                padding: 12px;
                text-align: center;
            }

            .cart-table td {
                padding: 15px;
                vertical-align: middle;
                border-bottom: 1px solid #eee;
            }

            .cart-table tr:nth-child(even) {
                background-color: rgba(255, 160, 122, 0.1);
            }

            .cart-table tr:hover {
                background-color: rgba(255, 127, 80, 0.15);
            }

            .product-img {
                width: 80px;
                height: 80px;
                object-fit: cover;
                border-radius: 5px;
                border: 1px solid #ddd;
            }

            .quantity-input {
                width: 60px;
                text-align: center;
                padding: 5px;
                border: 1px solid var(--beige-dark);
                border-radius: 4px;
            }

            .btn-orange {
                background-color: var(--orange-primary);
                color: white;
                border: none;
                padding: 10px 20px;
                border-radius: 5px;
                transition: all 0.3s;
            }

            .btn-orange:hover {
                background-color: var(--orange-dark);
                color: white;
            }

            .btn-beige {
                background-color: var(--beige-dark);
                color: var(--text-dark);
                border: none;
                padding: 10px 20px;
                border-radius: 5px;
                transition: all 0.3s;
            }

            .btn-beige:hover {
                background-color: #C0A080;
                color: white;
            }

            .total-row {
                font-weight: bold;
                background-color: rgba(255, 127, 80, 0.2) !important;
            }

            .discount-badge {
                background-color: var(--orange-light);
                color: var(--text-dark);
                padding: 3px 8px;
                border-radius: 10px;
                font-size: 12px;
                font-weight: bold;
            }

            .empty-cart {
                text-align: center;
                padding: 50px;
                background-color: white;
                border-radius: 10px;
                box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            }

            .empty-cart-icon {
                font-size: 50px;
                color: var(--orange-primary);
                margin-bottom: 20px;
            }
        </style>
    </head>
    <body>
        
        <%@ include file="../header.jsp" %>
        <div class="container cart-container">
            <h2 class="cart-header text-center mb-4">Your Shopping Cart</h2>

            <!-- Messages -->
            <c:if test="${not empty error}">
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    ${error}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                <c:set var="error" scope="session" value="${null}"/>
            </c:if>
            <c:if test="${not empty message}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    ${message}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                <c:set var="error" scope="session" value="${null}"/>
            </c:if>

            <!-- Check if cart is empty -->
            <c:choose>
                <c:when test="${empty cartItems}">
                    <div class="empty-cart">
                        <div class="empty-cart-icon">🛒</div>
                        <h3>Your Cart is Empty</h3>
                        <p class="mb-4">Start shopping to add items to your cart</p>
                        <a href="${pageContext.request.contextPath}/Products" class="btn btn-orange">
                            Browse Products
                        </a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-responsive">
                        <c:set var="itemsPerPage" value="5" />
                        <c:set var="currentPage" value="${param.page != null ? param.page : 1}" />
                        <c:set var="totalItems" value="${fn:length(cartItems)}" />
                        <c:set var="startIndex" value="${(currentPage - 1) * itemsPerPage}" />
                        <c:set var="endIndex" value="${startIndex + itemsPerPage}" />
                        <table class="table cart-table">
                            <thead>
                                <tr>
                                    <th>Product</th>
                                    <th>Price</th>
                                    <th>Size</th>
                                    <th>Color</th>
                                    <th>Quantity</th>
                                    <th>Total</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <c:set var="grandTotal" value="0" />
                            <c:forEach var="item" items="${cartItems}">
                                <c:set var="priceDouble" value="${item.productDetailID.price + 0}" />
                                <c:set var="itemTotal" value="${priceDouble * item.quantity}" />
                                <c:set var="grandTotal" value="${grandTotal + itemTotal}" />
                            </c:forEach>
                            <tbody>
                                <c:set var="totalCost" value="0" />
                                <c:forEach var="i" begin="${startIndex}" end="${endIndex - 1}">
                                    <c:if test="${i < totalItems}">
                                        <c:set var="item" value="${cartItems[i]}" />
                                        <c:set var="priceDouble" value="${item.productDetailID.price + 0}" />
                                        <c:set var="itemTotal" value="${priceDouble * item.quantity}" />
                                        <c:set var="totalCost" value="${totalCost + itemTotal}" />

                                        <tr class="cart-item">
                                            <td>
                                                <div class="d-flex align-items-center">
                                                    <img src="${item.productDetailID.productImg}" alt="${item.productID.name}" class="product-img me-3">
                                                    <div>
                                                        <h6 class="mb-1">
                                                            <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${item.productID.productID}" 
                                                               class="text-decoration-none">
                                                                ${item.productID.name}
                                                            </a>
                                                        </h6>
                                                        <small class="text-muted">${item.productID.descriptionSummary}</small>
                                                    </div>
                                                </div>
                                            </td>
                                            <td>
                                                <fmt:formatNumber value="${item.productDetailID.price}" type="currency" currencyCode="USD"/>
                                            </td>
                                            <td>${item.productDetailID.size}</td>
                                            <td>
                                                <span class="color-swatch" style="background-color: ${item.productDetailID.color};"></span>
                                                ${item.productDetailID.color}
                                            </td>
                                            <td>
                                                <form action="${pageContext.request.contextPath}/CartServlet" method="post" class="d-inline">
                                                    <input type="hidden" name="action" value="update"/>
                                                    <input type="hidden" name="cartId" value="${item.cartID}"/>
                                                    <div class="input-group" style="width: 120px;">
                                                        <input type="number" 
                                                               name="quantity" 
                                                               value="${item.quantity}" 
                                                               min="1" 
                                                               max="${item.productDetailID.stock}"
                                                               class="form-control quantity-input" 
                                                               onchange="validateAndSubmit(this)"/>
                                                    </div>
                                                </form>
                                                <div class="text-muted small mt-1">Stock: ${item.productDetailID.stock}</div>
                                            </td>
                                            <td>
                                                <fmt:formatNumber value="${itemTotal}" type="currency" currencyCode="USD"/>
                                            </td>
                                            <td>
                                                <form action="${pageContext.request.contextPath}/CartServlet" method="post">
                                                    <input type="hidden" name="action" value="remove"/>
                                                    <input type="hidden" name="cartId" value="${item.cartID}"/>
                                                    <button type="submit" class="btn btn-sm btn-outline-danger">
                                                        Remove
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                        <c:set var="totalCost" value="${totalCost + itemTotal}" />
                                    </c:if>
                                </c:forEach>
                            </tbody>
                            <tfoot>
                                <tr class="total-row">
                                    <td colspan="5" class="text-end"><strong>Grand Total:</strong></td>
                                    <td>
                                        <strong><fmt:formatNumber value="${grandTotal}" type="currency" currencyCode="USD"/></strong>
                                    </td>
                                    <td></td>
                                </tr>
                            </tfoot>
                        </table>
                        <div class="d-flex justify-content-center mt-4">
                            <c:if test="${currentPage > 1}">
                                <a href="?page=${currentPage - 1}" class="btn btn-outline-primary me-2">Previous</a>
                            </c:if>
                            <c:if test="${endIndex < totalItems}">
                                <a href="?page=${currentPage + 1}" class="btn btn-outline-primary">Next</a>
                            </c:if>
                        </div>
                    </div>

                    <div class="d-flex justify-content-between mt-4">
                        <a href="${pageContext.request.contextPath}/Products" class="btn btn-beige">
                            Continue Shopping
                        </a>
                        <form action="${pageContext.request.contextPath}/CheckOutServlet" method="get">
                            <button type="submit" class="btn btn-orange">
                                Proceed to Checkout
                            </button>
                        </form>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script>
                                                                   // Simple quantity validation
                                                                   document.querySelectorAll('.quantity-input').forEach(input => {
                                                                       input.addEventListener('change', function () {
                                                                           const max = parseInt(this.getAttribute('max'));
                                                                           const value = parseInt(this.value);

                                                                           if (value < 1)
                                                                               this.value = 1;
                                                                           if (value > max)
                                                                               this.value = max;
                                                                       });
                                                                   });
                                                                   function validateAndSubmit(input) {
                                                                       // Ensure value stays within min/max bounds
                                                                       const min = parseInt(input.min);
                                                                       const max = parseInt(input.max);
                                                                       let value = parseInt(input.value);

                                                                       if (isNaN(value))
                                                                           value = min;
                                                                       if (value < min)
                                                                           value = min;
                                                                       if (value > max)
                                                                           value = max;

                                                                       input.value = value;
                                                                       input.form.submit();
                                                                   }

        </script>
        
        <%@ include file="../footer.jsp" %>
    </body>
</html>
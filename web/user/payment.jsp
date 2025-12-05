<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <title>Payment</title>
        <meta charset="UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>
            body {
                background-color: #fef4e8;
                font-family: 'Segoe UI', sans-serif;
            }
            .order-box {
                border: 1px solid #ccc;
                background: #fff;
                padding: 20px;
                margin-top: 30px;
                border-radius: 6px;
            }
            .order-item img {
                width: 70px;
                height: 70px;
                object-fit: cover;
                border-radius: 6px;
            }
            .order-item {
                border-top: 1px solid #eee;
                padding-top: 15px;
                margin-top: 15px;
            }
            .shipping-address {
                background: #fff;
                padding: 20px;
                border-radius: 6px;
                margin-top: 30px;
                border: 1px solid #ccc;
            }
            .shipping-address i {
                float: right;
                cursor: pointer;
            }
            .text-primary {
                color: #007bff;
            }
        </style>
    </head>
    <body>

        <%@ include file="../header.jsp" %>
        <div class="container">
            <c:set var="grandTotal" value="0" />
            <c:forEach var="item" items="${cartItems}">
                <c:set var="priceDouble" value="${item.productDetailID.price + 0}" />
                <c:set var="itemTotal" value="${priceDouble * item.quantity}" />
                <c:set var="grandTotal" value="${grandTotal + itemTotal}" />
            </c:forEach>

            <c:set var="discountRate" value="${discountPercentage / 100}" />
            <c:set var="discountAmount" value="${grandTotal * discountRate}" />
            <c:set var="finalTotal" value="${grandTotal - discountAmount}" />
            <!-- Order Summary -->

            <div class="order-box">
                <h5 class="fw-bold mb-3">Order Summary</h5>
                <div class="d-flex justify-content-between">
                    <span>Cart Total</span>
                    <span>$ <fmt:formatNumber value="${grandTotal}" type="number" /></span>
                </div>
                <div class="d-flex justify-content-between text-danger">
                    <span>Discount</span>
                    <span>- $ <fmt:formatNumber value="${discountAmount}" type="number" /></span>
                </div>
                <hr>

                <div class="d-flex justify-content-between fw-bold fs-5">
                    <span>Order Total</span>
                    <span>$ <fmt:formatNumber value="${finalTotal}" type="number" /></span>
                </div>
                <p class="text-muted mt-1">${fn:length(cartItems)} Item(s) in Cart</p>

                <!-- Cart Items -->
                <c:set var="itemsPerPage" value="3" />
                <c:set var="currentPage" value="${param.page != null ? param.page : 1}" />
                <c:set var="start" value="${(currentPage - 1) * itemsPerPage}" />
                <c:set var="end" value="${start + itemsPerPage}" />
                <c:set var="totalItems" value="${fn:length(cartItems)}" />
                <c:forEach var="i" begin="${start}" end="${end - 1}">
                    <c:if test="${i < totalItems}">
                        <c:set var="item" value="${cartItems[i]}" />
                        <div class="d-flex align-items-start mb-3 order-item">
                            <img src="${item.productDetailID.productImg}" alt="Product Image" class="img-thumbnail me-3">
                            <div>
                                <div class="fw-bold">${item.productID.name}</div>
                                <div>QTY: ${item.quantity}</div>
                                <div>Size: ${item.productDetailID.size}</div>
                                <div>Color: ${item.productDetailID.color}</div>
                            </div>
                            <div class="ms-auto">$ ${item.quantity * item.productDetailID.price}</div>
                        </div>
                    </c:if>
                </c:forEach>

                <div class="mt-3 d-flex justify-content-between">
                    <c:if test="${currentPage > 1}">
                        <a href="?page=${currentPage - 1}" class="btn btn-outline-primary">Previous</a>
                    </c:if>
                    <c:if test="${end < totalItems}">
                        <a href="?page=${currentPage + 1}" class="btn btn-outline-primary ms-auto">Next</a>
                    </c:if>
                </div>
            </div>

            <!-- Shipping Address -->
            <div class="shipping-address">
                <h6 class="fw-bold">Shipping Address:
                    <a href="checkout.jsp"><i class="bi bi-pencil-square text-primary" title="Edit"></i></a>
                </h6>
                <p>
                    <c:if test="${not empty sessionScope.firstName || not empty sessionScope.lastName}">
                        ${sessionScope.firstName} ${sessionScope.lastName} <br>
                    </c:if>

                    <c:if test="${not empty sessionScope.company}">
                        ${sessionScope.company} <br>
                    </c:if>

                    <c:if test="${not empty sessionScope.streetAddress}">
                        ${sessionScope.streetAddress} <br>
                    </c:if>

                    <c:if test="${not empty sessionScope.zipCode}">
                        ${sessionScope.zipCode} <br>
                    </c:if>

                    <c:if test="${not empty sessionScope.phone}">
                        <span class="text-primary">${sessionScope.phone}</span><br>
                    </c:if>

                    <c:if test="${not empty sessionScope.email}">
                        <small class="text-muted">${sessionScope.email}</small>
                    </c:if>
                </p>
            </div>

        </div>
        <c:set var="VNDTotal" value="${finalTotal * 100}" />
        <form action="${pageContext.request.contextPath}/payment" method="post" class="d-flex justify-content-center mt-4">
            <input type="hidden" name="totalBill" value="${VNDTotal}">
            <button type="submit" class="btn btn-success btn-lg px-4">
                <i class="bi bi-bag-check me-2"></i> Place Order
            </button>
        </form>
        <!-- Bootstrap and Icons -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

        <%@ include file="../footer.jsp" %>
    </body>
</html>

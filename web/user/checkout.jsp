<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
    <title>Checkout - Shipping Address</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #4a6baf;
            --secondary-color: #f8f9fa;
            --accent-color: #ff6b6b;
            --text-color: #333;
            --light-gray: #e9ecef;
        }

        body {
            background-color: #f5f5f5;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .checkout-container {
            padding: 30px;
            background: white;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .checkout-header {
            color: var(--primary-color);
            border-bottom: 2px solid var(--light-gray);
            padding-bottom: 15px;
            margin-bottom: 25px;
        }

        .form-section {
            margin-bottom: 25px;
            padding: 20px;
            background: var(--secondary-color);
            border-radius: 5px;
        }

        .form-section h2 {
            font-size: 1.2rem;
            color: var(--primary-color);
            margin-bottom: 15px;
        }

        .required-field::after {
            content: " *";
            color: var(--accent-color);
        }

        .btn-primary {
            background-color: var(--primary-color);
            border-color: var(--primary-color);
        }

        .btn-outline-secondary {
            border-color: var(--primary-color);
            color: var(--primary-color);
        }

        .btn-outline-secondary:hover {
            background-color: var(--primary-color);
            color: white;
        }

        .form-control:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 0.25rem rgba(74, 107, 175, 0.25);
        }

        .order-summary {
            background: white;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .order-item img {
            width: 80px;
            border-radius: 5px;
        }
    </style>
</head>
<body>

<%@ include file="../header.jsp" %>

<div class="container my-5">
    <div class="row">
        <!-- Left: Shipping Address -->
        <div class="col-md-7">
            <div class="checkout-container">
                <h1 class="checkout-header">Shipping Address</h1>

                <form action="CheckOutServlet" method="post" id="checkoutForm">
                    <div class="form-section">
                        <h2>Account Information</h2>
                        <div class="mb-3">
                            <label for="email" class="form-label required-field">Email Address</label>
                            <input type="email" class="form-control" id="email" name="email" 
                                   value="${user.email}" required readonly>
                        </div>
                    </div>

                    <div class="form-section">
                        <h2>Shipping Information</h2>
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="firstName" class="form-label required-field">First Name</label>
                                <input type="text" class="form-control" id="firstName" name="firstName" 
                                       value="${user.username}" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label for="lastName" class="form-label required-field">Last Name</label>
                                <input type="text" class="form-control" id="lastName" name="lastName" required>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label for="company" class="form-label">Company (Optional)</label>
                            <input type="text" class="form-control" id="company" name="company">
                        </div>

                        <div class="mb-3">
                            <label for="streetAddress" class="form-label required-field">Street Address</label>
                            <input type="text" class="form-control" id="streetAddress" name="streetAddress" 
                                   value="${user.address}" required>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="zipCode" class="form-label">Zip/Postal Code</label>
                                <input type="text" class="form-control" id="zipCode" name="zipCode">
                            </div>

                            <div class="col-md-6 mb-3">
                                <label for="phone" class="form-label required-field">Phone Number</label>
                                <input type="tel" class="form-control" id="phone" name="phone" 
                                       value="${user.phone}" required>
                                <small class="text-muted">For delivery updates</small>
                            </div>
                        </div>
                    </div>

                    <div class="d-flex justify-content-between mt-4">
                        <a href="${pageContext.request.contextPath}/CartServlet" class="btn btn-outline-secondary">
                            <i class="bi bi-arrow-left"></i> BACK TO CART
                        </a>
                        <button type="submit" class="btn btn-primary">
                            NEXT <i class="bi bi-arrow-right"></i>
                        </button>
                    </div>
                </form>
            </div>
        </div> <!-- ✅ closes col-md-7 -->

        <!-- Right: Order Summary -->
        <div class="col-md-5">
            <div class="order-summary p-4">
                <h4 class="mb-3">Order Summary</h4>
                <p>${cart.total()} Item(s) in Cart</p>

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
        </div> <!-- ✅ closes col-md-5 -->
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<%@ include file="../footer.jsp" %>
</body>
</html>

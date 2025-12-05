<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Order Management</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
        <style>
            body {
                background-color: #f8f9fa;
            }
            .table td, .table th {
                vertical-align: middle;
            }
            .badge-status {
                font-size: 0.9em;
            }
        </style>
    </head>
    <body>
        <div class="container my-5">
            <a href="AdminServlet" class="btn btn-secondary mb-3">
                &larr; Back to Admin Dashboard
            </a>
            <div class="card shadow">
                <div class="card-header bg-primary text-white">
                    <h4 class="mb-0">Order Management</h4>
                </div>
                <div class="card-body table-responsive">
                    <table class="table table-bordered table-hover align-middle">
                        <thead class="table-light">
                            <tr class="text-center">
                                <th>Order ID</th>
                                <th>User</th>
                                <th>Product</th>
                                <th>Qty</th>
                                <th>Price</th>
                                <th>Delivery Status</th>
                                <th>Paided</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="od" items="${orders}">
                                <tr>
                                    <td class="text-center">${od.orderID.orderID}</td>
                                    <td>${od.orderID.userID.username}</td>
                                    <td>${od.productID.name}</td>
                                    <td class="text-center">${od.quantity}</td>
                                    <td>$${od.price}</td>
                                    <td class="text-center">
                                        <c:choose>
                                            <c:when test="${od.deliveryStatus eq 'Cancelled'}">
                                                <span class="badge bg-danger badge-status">Cancelled</span>
                                            </c:when>
                                            <c:when test="${od.deliveryStatus eq 'Shipping'}">
                                                <span class="badge bg-info text-dark badge-status">Shipping</span>
                                            </c:when>
                                            <c:when test="${od.deliveryStatus eq 'Pending'}">
                                                <span class="badge bg-warning text-dark badge-status">Pending</span>
                                            </c:when>
                                            <c:when test="${od.deliveryStatus eq 'Delivered'}">
                                                <span class="badge bg-success badge-status">Delivered</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary badge-status">${od.deliveryStatus}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="text-center">
                                        <c:choose>
                                            <c:when test="${od.paided}">
                                                <span class="badge bg-success badge-status">Yes</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary badge-status">No</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="text-center">
                                        <c:if test="${od.deliveryStatus == 'Cancelled' && !od.paided}">
                                            <form action="AdminPaymentServlet" method="post">
                                                <input type="hidden" name="action" value="refund"/>
                                                <input type="hidden" name="orderDetailID" value="${od.orderDetailID}"/>
                                                <input type="hidden" name="amount" value="${od.price}"/>
                                                <button type="submit" class="btn btn-danger btn-sm">Refund</button>
                                            </form>
                                        </c:if>

                                        <c:if test="${od.deliveryStatus == 'Delivered' && !od.paided}">
                                            <form action="AdminPaymentServlet" method="post">
                                                <input type="hidden" name="action" value="payShop"/>
                                                <input type="hidden" name="orderDetailID" value="${od.orderDetailID}"/>
                                                <input type="hidden" name="amount" value="${od.price}"/>
                                                <button type="submit" class="btn btn-success btn-sm">Pay Shop</button>
                                            </form>
                                        </c:if>

                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
        <div class="mt-3 d-flex justify-content-center">
            <nav>
                <ul class="pagination">
                    <c:if test="${currentPage > 1}">
                        <li class="page-item">
                            <a class="page-link" href="OrderManagement?page=${currentPage - 1}">&laquo; Prev</a>
                        </li>
                    </c:if>

                    <c:forEach var="i" begin="1" end="${totalPages}">
                        <li class="page-item ${i == currentPage ? 'active' : ''}">
                            <a class="page-link" href="OrderManagement?page=${i}">${i}</a>
                        </li>
                    </c:forEach>

                    <c:if test="${currentPage < totalPages}">
                        <li class="page-item">
                            <a class="page-link" href="OrderManagement?page=${currentPage + 1}">Next &raquo;</a>
                        </li>
                    </c:if>
                </ul>
            </nav>
        </div>

    </body>
</html>

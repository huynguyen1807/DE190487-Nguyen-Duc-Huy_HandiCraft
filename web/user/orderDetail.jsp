<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Order Details</title>

        <!-- Bootstrap 5 CDN -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

        <style>
            .table td img {
                vertical-align: middle;
                width: 50px;
                height: 50px;
                object-fit: cover;
                border-radius: 6px;
                margin-right: 10px;
            }

            .table td span {
                vertical-align: middle;
            }

            .table tbody tr:hover {
                background-color: #f9f9f9;
            }

            h2 {
                font-weight: bold;
            }
        </style>
    </head>
    <body>

        <%@ include file="../header.jsp" %>
        <div class="container my-5">
            <h2 class="text-center mb-4">Order Details</h2>

            <c:if test="${empty orderDetails}">
                <div class="alert alert-info text-center">You have no orders yet.</div>
            </c:if>

            <c:if test="${not empty orderDetails}">
                <div class="table-responsive gray-sm rounded bg-white">
                    <table class="table table-bordered align-middle text-center">
                        <thead class="table-dark">
                            <tr>
                                <th>Order ID</th>
                                <th>Product</th>
                                <th>Quantity</th>
                                <th>Unit Price</th>
                                <th>Delivery Status</th>
                                <th>Shop Confirmed</th>
                                <th>Total</th>
                                <th>Received?</th>
                                <th>Cancel</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="od" items="${orderDetails}">
                                <tr>
                                    <td>#${od.orderID.orderID}</td>
                                    <td class="text-start">
                                        <img src="${od.productDetailID.productImg}" alt="${od.productID.name}">
                                        <span>${od.productID.name}</span>
                                    </td>
                                    <td>${od.quantity}</td>
                                    <td>$${od.price}</td>
                                    <td>
                                        <span class="badge bg-warning text-dark">${od.deliveryStatus}</span>
                                    </td>
                                    <td>
                                        <span class="badge ${od.isConfirmed ? 'bg-success' : 'bg-secondary'}">
                                            ${od.isConfirmed ? 'Confirmed' : 'Not Confirmed'}
                                        </span>
                                    </td>
                                    <td>
                                        <strong>$${od.price * od.quantity}</strong>
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${od.deliveryStatus eq 'Shipping'}">
                                                <form action="OrderDetailServlet" method="post" onsubmit="return confirm('Confirm that you received this order?');">
                                                    <input type="hidden" name="action" value="userConfirmReceived" />
                                                    <input type="hidden" name="orderDetailID" value="${od.orderDetailID}" />
                                                    <button type="submit" class="btn btn-success btn-sm">Confirm Received</button>
                                                </form>
                                            </c:when>
                                            <c:when test="${od.deliveryStatus eq 'Delivered'}">
                                                <span class="text-success fw-bold">✔ Delivered</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">N/A</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${od.deliveryStatus eq 'Pending' || od.deliveryStatus eq 'Shipping'}">
                                                <form action="OrderDetailServlet" method="post" onsubmit="return confirm('Bạn chắc chắn muốn hủy đơn hàng?');">
                                                    <input type="hidden" name="orderDetailID" value="${od.orderDetailID}" />
                                                    <input type="hidden" name="action" value="cancelOrder" />
                                                    <c:if test="${od.deliveryStatus eq 'Pending' || od.deliveryStatus eq 'Shipping'}">
                                                        <textarea name="reason" placeholder="Lý do hủy đơn..." required></textarea>
                                                        <button type="submit" class="btn btn-danger btn-sm mt-1">Cancel</button>
                                                    </c:if>
                                                </form>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">Not cancellable</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div>

        <!-- Bootstrap JS (optional) -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

        <%@ include file="../footer.jsp" %>
    </body>
</html>

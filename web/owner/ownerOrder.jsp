<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Owner Orders</title>
        <style>
            body {
                font-family: 'Segoe UI', sans-serif;
                margin: 20px;
                background-color: #f7f9fc;
            }

            a.back-home {
                text-decoration: none;
                color: #007bff;
                font-weight: 600;
                margin-bottom: 20px;
                display: inline-block;
            }

            a.back-home:hover {
                text-decoration: underline;
            }

            h1 {
                color: #333;
                margin-bottom: 20px;
            }

            table {
                border-collapse: collapse;
                width: 100%;
                background-color: white;
                box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
            }

            th, td {
                border: 1px solid #ddd;
                padding: 12px;
                text-align: left;
            }

            th {
                background-color: #f1f3f5;
                color: #333;
            }

            tr:nth-child(even) {
                background-color: #f9f9f9;
            }

            .badge {
                padding: 5px 10px;
                border-radius: 12px;
                font-size: 13px;
                font-weight: bold;
            }

            .bg-success {
                background-color: #d4edda;
                color: #155724;
            }

            .bg-danger {
                background-color: #f8d7da;
                color: #721c24;
            }

            .btn {
                padding: 6px 12px;
                font-size: 13px;
                border: none;
                border-radius: 6px;
                cursor: pointer;
                margin-right: 5px;
            }

            .btn-primary {
                background-color: #007bff;
                color: white;
            }

            .btn-primary:hover {
                background-color: #0056b3;
            }

            .btn-danger {
                background-color: #dc3545;
                color: white;
            }

            .btn-danger:hover {
                background-color: #b02a37;
            }

            .input-reason {
                padding: 6px;
                font-size: 13px;
                border-radius: 6px;
                border: 1px solid #ccc;
                width: 160px;
            }
        </style>
    </head>
    <body>

        <a href="${pageContext.request.contextPath}/owners" class="back-home">← Back to Home</a>

        <h1>Orders Containing Your Products</h1>

        <c:if test="${empty ownerOrderDetails}">
            <p>No orders found for your products.</p>
        </c:if>

        <c:if test="${not empty ownerOrderDetails}">
            <table>
                <thead>
                    <tr>
                        <th>Order ID</th>
                        <th>Product Name</th>
                        <th>Product Size</th>
                        <th>Product Color</th>
                        <th>Quantity</th>
                        <th>Price</th>
                        <th>Payment Status</th>
                        <th>Delivery Status</th>
                        <th>Confirmed</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="od" items="${ownerOrderDetails}">
                        <tr>
                            <td>${od.orderID.orderID}</td>
                            <td>${od.productID.name}</td>
                            <td>${od.productDetailID.size}</td>
                            <td>${od.productDetailID.color}</td>
                            <td>${od.quantity}</td>
                            <td>${od.productDetailID.price}</td>
                            <td>${od.orderID.paymentStatus}</td>
                            <td>${od.deliveryStatus}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${od.isConfirmed}">
                                        <span class="badge bg-success">Confirmed</span>
                                    </c:when>
                                    <c:when test="${od.deliveryStatus eq 'Cancelled'}">
                                        <span class="badge bg-danger">Cancelled</span>
                                    </c:when>
                                    <c:otherwise>
                                        <div style="display: flex; gap: 5px; flex-wrap: wrap;">
                                            <!-- Confirm Form -->
                                            <form action="OwnerOrderServlet" method="post">
                                                <input type="hidden" name="orderDetailID" value="${od.orderDetailID}" />
                                                <button type="submit" name="action" value="confirm" class="btn btn-primary">Confirm</button>
                                            </form>

                                            <!-- Cancel Form -->
                                            <form action="OwnerOrderServlet" method="post" style="display: flex; gap: 5px;">
                                                <input type="hidden" name="orderDetailID" value="${od.orderDetailID}" />
                                                <input type="text" name="cancelReason" placeholder="Reason for cancel" class="input-reason" required />
                                                <button type="submit" name="action" value="cancel" class="btn btn-danger">Cancel</button>
                                            </form>
                                        </div>

                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
        <c:if test="${totalPages > 1}">
            <div style="margin-top: 20px; text-align: center;">
                <c:forEach var="i" begin="1" end="${totalPages}">
                    <c:choose>
                        <c:when test="${i == currentPage}">
                            <span style="margin: 0 5px; font-weight: bold;">${i}</span>
                        </c:when>
                        <c:otherwise>
                            <a href="OwnerOrderServlet?page=${i}" style="margin: 0 5px; color: #007bff;">${i}</a>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </div>
        </c:if>


    </body>
</html>

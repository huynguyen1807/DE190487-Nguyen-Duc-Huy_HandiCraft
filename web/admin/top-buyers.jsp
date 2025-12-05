<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Top Buyers</title>

        <!-- Bootstrap CSS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" />

        <!-- FontAwesome -->
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />

        <style>
            body {
                font-family: 'Segoe UI', sans-serif;
                margin: 0;
                background-color: #f8f9fa;
            }

            .sidebar {
                width: 250px;
                height: 100vh;
                position: fixed;
                top: 0;
                left: 0;
                overflow-y: auto;
                background-color: #fff;
                padding: 30px 20px;
                box-shadow: 2px 0 5px rgba(0,0,0,0.1);
            }

            .main-content {
                margin-left: 270px;
                padding: 30px;
            }

            .card {
                background-color: white;
                border-radius: 12px;
                padding: 20px;
                box-shadow: 0 2px 8px rgba(0,0,0,0.1);
            }

            h3 {
                margin-bottom: 20px;
                color: #343a40;
            }

            .user-item {
                margin-bottom: 15px;
                font-size: 16px;
            }

            .user-item a {
                text-decoration: none;
                color: #007bff;
            }

            .user-item a:hover {
                text-decoration: underline;
            }

            table {
                width: 100%;
                border-collapse: collapse;
            }

            th, td {
                padding: 12px;
                text-align: left;
                border-bottom: 1px solid #dee2e6;
            }

            th {
                background-color: #f1f3f5;
                color: #495057;
            }

            .pagination {
                margin-top: 20px;
            }

            .pagination a {
                margin: 0 5px;
                text-decoration: none;
                color: #007bff;
                font-weight: bold;
            }

            .pagination a b {
                color: #212529;
            }

            .empty-message {
                font-style: italic;
                color: #888;
                margin-top: 20px;
            }

            .selected-header {
                margin-bottom: 15px;
                font-weight: bold;
                color: #212529;
            }

            ul.list-unstyled li {
                margin-bottom: 15px;
            }

            .btn-outline-primary {
                padding-left: 0.75rem;
            }
        </style>
    </head>
    <body>

        <!-- Sidebar -->
        <div class="sidebar">
            <h2 class="text-primary mb-4"><i class="fas fa-chart-line me-2"></i> Architect</h2>
            <ul class="list-unstyled">
                <li>
                    <a href="${pageContext.request.contextPath}/AdminServlet">
                        <i class="fas fa-tachometer-alt"></i> Admin Dashboard
                    </a>
                </li>
                <li>
                    <a href="UserManagementServlet" class="text-dark text-decoration-none">
                        <i class="fas fa-users me-2"></i> User Management
                    </a>
                </li>
                <li>
                    <a href="${pageContext.request.contextPath}/AdminServlet?action=topBuyers" class="text-dark text-decoration-none">
                        <i class="fas fa-user-tie me-2"></i> Top Buyers
                    </a>
                </li>
                <li>
                    <form action="${pageContext.request.contextPath}/AdminServlet" method="post" style="margin: 0;">
                        <input type="hidden" name="action" value="viewBestSellers"/>
                        <button type="submit" class="btn btn-outline-primary w-100 text-start">
                            <i class="fas fa-star me-2"></i> Best Sellers
                        </button>
                    </form>
                </li>
                <li>
                    <a href="OrderManagement" class="text-dark text-decoration-none">
                        <i class="fas fa-box me-2"></i> Orders Management
                    </a>
                </li>
            </ul>
        </div>

        <!-- Main Content -->
        <div class="main-content">
            <div class="container-fluid">
                <div class="row g-4">

                    <!-- Left Column: Top Buyers -->
                    <div class="col-md-4">
                        <div class="card">
                            <h3>Top 5 Buyers</h3>
                            <c:forEach var="buyer" items="${topBuyers}">
                                <div class="user-item">
                                    <a href="AdminServlet?action=topBuyers&userId=${buyer.userID}&page=1">
                                        ${buyer.username} -
                                        <fmt:formatNumber value="${buyer.userTotalSpent}" type="currency" currencySymbol="$" />
                                    </a>
                                </div>
                            </c:forEach>
                        </div>
                    </div>

                    <!-- Right Column: Orders -->
                    <div class="col-md-8">
                        <div class="card">
                            <c:if test="${not empty orders}">
                                <h3 class="selected-header">Orders for ${selectedUserName}</h3>
                                <table>
                                    <tr>
                                        <th>Order ID</th>
                                        <th>Date</th>
                                        <th>Total</th>
                                    </tr>
                                    <c:forEach var="order" items="${orders}">
                                        <tr>
                                            <td>${order.orderID}</td>
                                            <td><fmt:formatDate value="${order.orderDate}" pattern="yyyy-MM-dd" /></td>
                                            <td><fmt:formatNumber value="${order.totalAmount}" type="currency" currencySymbol="$" /></td>
                                        </tr>
                                    </c:forEach>
                                </table>

                                <div class="pagination">
                                    <c:forEach begin="1" end="${totalPages}" var="i">
                                        <a href="AdminServlet?action=topBuyers&userId=${selectedUserId}&page=${i}">
                                            <c:choose>
                                                <c:when test="${i == currentPage}"><b>${i}</b></c:when>
                                                <c:otherwise>${i}</c:otherwise>
                                            </c:choose>
                                        </a>
                                    </c:forEach>
                                </div>
                            </c:if>

                            <c:if test="${empty orders}">
                                <p class="empty-message">Select a user to view their orders.</p>
                            </c:if>
                        </div>
                    </div>

                </div>
            </div>
        </div>

    </body>
</html>

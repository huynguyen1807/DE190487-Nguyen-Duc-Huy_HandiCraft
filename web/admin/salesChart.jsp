<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Monthly Sales Chart</title>
        <link rel="stylesheet" href="css/admin.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <style>
            .chart-container {
                width: 100%;
            }
            .top-products {
                background-color: #ffffff;
                padding: 20px;
                border-radius: 8px;
            }
            .top-products h5 {
                margin-bottom: 15px;
            }
        </style>
    </head>
    <body>
        <!-- Sidebar -->
        <div class="sidebar">
            <h2>Architect</h2>
            <ul>
                <li>
                    <a href="${pageContext.request.contextPath}/AdminServlet">
                        <i class="fas fa-tachometer-alt"></i> Admin Dashboard
                    </a>
                </li>
                <li><a href="UserManagementServlet">User Management</a></li>
                <li><a href="#">Top Buyers</a></li>
                <li>
                    <form action="${pageContext.request.contextPath}/AdminServlet" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="viewBestSellers"/>
                        <button type="submit" class="btn btn-outline-primary w-100 text-start">
                            <i class="fas fa-star"></i> Best Sellers
                        </button>
                    </form>
                </li>
                <li><a href="OrderManagement">Orders Management</a></li>
            </ul>
        </div>

        <!-- Main Content -->
        <div class="main">
            <div class="topbar">
                <div class="search-box">
                    <input type="text" placeholder="Search...">
                </div>
                <div class="icons">
                    <i class="fa fa-bell"></i>
                    <i class="fa fa-user-circle"></i>
                    <a href="${pageContext.request.contextPath}/LogoutServlet" class="logout-link">Logout</a>
                </div>
            </div>

            <div class="content">
                <h3 class="mb-4">Monthly Sales - ${year}</h3>
                <div class="row">
                    <!-- Chart Column -->
                    <div class="col-md-8">
                        <div class="chart-container">
                            <canvas id="salesChart" width="400" height="250"></canvas>
                        </div>
                    </div>

                    <!-- Top Products Column -->
                    <div class="col-md-4">
                        <div class="top-products shadow-sm">
                            <h5>Top 5 Best-Selling Products</h5>
                            <table class="table table-bordered table-sm">
                                <thead class="table-light">
                                    <tr>
                                        <th>Product</th>
                                        <th>Sold</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="item" items="${bestSellingProducts}">
                                        <tr>
                                            <td>${item[0]}</td> <!-- productName -->
                                            <td>${item[1]}</td> <!-- totalSold -->
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Chart Script -->
        <script>
            const ctx = document.getElementById('salesChart').getContext('2d');
            const salesChart = new Chart(ctx, {
                type: 'bar',
                data: {
                    labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'],
                    datasets: [{
                            label: 'Sales (USD)',
                            data: [
            <c:forEach begin="1" end="12" var="i">
                ${monthlySales[i] != null ? monthlySales[i] : 0}<c:if test="${i < 12}">,</c:if>
            </c:forEach>
                            ],
                            backgroundColor: 'rgba(75, 192, 192, 0.6)',
                                    borderColor: 'rgba(75, 192, 192, 1)',
                            borderWidth: 1
                        }]
                },
                options: {
                    responsive: true,
                    scales: {
                        y: {
                            beginAtZero: true,
                            ticks: {
                                callback: function (value) {
                                    return new Intl.NumberFormat('en-US', {
                                        style: 'currency',
                                        currency: 'USD'
                                    }).format(value);
                                }
                            }
                        }
                    }
                }
            });
        </script>
    </body>
</html>

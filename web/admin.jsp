<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Admin Dashboard</title>
        <link rel="stylesheet" href="css/admin.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <style>
            .sidebar {
                width: 240px;
                background-color: #f8f9fa;
                padding: 20px;
                height: 100vh;
                position: fixed;
            }
            .sidebar h2 {
                font-size: 24px;
                font-weight: bold;
            }
            .sidebar ul {
                list-style: none;
                padding-left: 0;
            }
            .sidebar ul li {
                margin: 15px 0;
            }
            .sidebar a, .sidebar button {
                text-decoration: none;
                color: #333;
                display: block;
                padding: 8px 12px;
                border-radius: 6px;
            }
            .sidebar a:hover, .sidebar button:hover {
                background-color: #e2e6ea;
            }
            .main {
                margin-left: 260px;
                padding: 30px;
            }
            .topbar {
                display: flex;
                justify-content: flex-end;
                align-items: center;
                margin-bottom: 20px;
            }
            .icons i {
                margin-right: 15px;
                font-size: 20px;
            }
            .cards {
                display: grid;
                grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
                gap: 20px;
            }
            .card {
                padding: 20px;
                border-radius: 12px;
                color: white;
            }
            .card.yellow {
                background-color: #f1c40f;
            }
            .card.red {
                background-color: #e74c3c;
            }
            .card.green {
                background-color: #2ecc71;
            }
            .card.blue {
                background-color: #3498db;
            }
        </style>
    </head>
    <body>

        <!-- Sidebar -->
        <div class="sidebar">
            <h2><i class="fas fa-chart-line"></i> Architect</h2>
            <ul>
                <li>
                    <a href="${pageContext.request.contextPath}/AdminServlet">
                        <i class="fas fa-tachometer-alt"></i> Admin Dashboard
                    </a>
                </li>
                <li><a href="UserManagementServlet"><i class="fas fa-users"></i> User Management</a></li>
                <li>
                    <a href="${pageContext.request.contextPath}/AdminServlet?action=topBuyers">
                        <i class="fas fa-user-tie"></i> Top Buyers
                    </a>
                </li>

                <li>
                    <form action="${pageContext.request.contextPath}/AdminServlet" method="post">
                        <input type="hidden" name="action" value="viewBestSellers"/>
                        <button type="submit" class="btn btn-outline-primary w-100 text-start">
                            <i class="fas fa-star"></i> Best Sellers
                        </button>
                    </form>
                </li>
                <li><a href="OrderManagement"><i class="fas fa-box"></i> Orders Management</a></li>
            </ul>
        </div>

        <!-- Main Content -->
        <div class="main">
            <div class="topbar">
                <div class="icons">
                    <i class="fa fa-bell"></i>
                    <i class="fa fa-user-circle"></i>
                    <a href="${pageContext.request.contextPath}/LogoutServlet" class="btn btn-outline-danger btn-sm">Logout</a>
                </div>
            </div>

            <div class="content">
                <h2 class="mb-3">Admin Analytics Dashboard</h2>
                <p class="mb-4">Overview of store performance and statistics.</p>

                <div class="cards">
                    <div class="card yellow">
                        <p>Registered Users</p>
                        <h3>${totalUsers}</h3>
                        <span>All-time signups</span>
                    </div>

                    <div class="card blue">
                        <p>Online Users</p>
                        <h3>${activeUsers}</h3>
                        <span style="color:#f1f1f1;">Currently active</span>
                    </div>

                    <div class="card red">
                        <p>Total Orders</p>
                        <h3>${totalOrders}</h3>
                        <span style="color:#f1f1f1;">Includes all time</span>
                    </div>

                    <div class="card green">
                        <p>Total Revenue</p>
                        <h3>$${totalRevenue}</h3>
                        <span style="color:#f1f1f1;">Completed payments</span>
                    </div>

                    <div class="card blue">
                        <p>Total Products</p>
                        <h3>${totalProducts}</h3>
                        <span style="color:#f1f1f1;">Across all categories</span>
                    </div>
                </div>
            </div>
        </div>

    </body>
</html>

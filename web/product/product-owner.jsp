<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product Management - Owner</title>
        <link rel="stylesheet" href="css/product-owner.css"/>
    </head>
    <body>
        <div style="padding: 15px 20px;">
            <a href="<%= request.getContextPath()%>/owners" style="text-decoration: none; color: #007bff; font-weight: 600;">
                ← Home
            </a>
        </div>
        <div class="container">
            <!-- Header -->
            <div class="header">
                <h1>Product Management</h1>
                <p>Manage your products efficiently</p>
            </div>

            <!-- Actions Bar -->
            <div class="actions-bar">
                <a href="${pageContext.request.contextPath}/ProductOwnerServlet?action=create" class="add-product-btn">
                    + Add New Product
                </a>

                <form method="get" action="${pageContext.request.contextPath}/ProductOwnerServlet" class="search-filters" style="display: flex; gap: 10px; align-items: center;">

                    <!-- Ô tìm kiếm + Nút Search -->
                    <input type="text" name="search" placeholder="Search products..."
                           value="${searchParam}" class="filter-input" style="flex: 1;" />

                    <button type="submit" class="filter-btn">Search</button>

                    <!-- Dropdown Category -->
                    <select name="category" class="filter-input" onchange="this.form.submit()">
                        <option value="">All Categories</option>
                        <c:forEach var="cat" items="${categoryList}">
                            <option value="${cat.name}" ${param.category == cat.name ? 'selected' : ''}>
                                ${cat.name}
                            </option>
                        </c:forEach>
                    </select>

                    <!-- Dropdown Sort -->
                    <select name="sort" class="filter-input" onchange="this.form.submit()">
                        <option value="default" ${param.sort == 'default' ? 'selected' : ''}>Default</option>
                        <option value="name_asc" ${param.sort == 'name_asc' ? 'selected' : ''}>Name A-Z</option>
                        <option value="name_desc" ${param.sort == 'name_desc' ? 'selected' : ''}>Name Z-A</option>
                    </select>
                </form>

            </div>

            <!-- Stats Bar -->
            <div class="stats-bar">
                <div class="stat-card"><div class="stat-number">${totalProducts}</div><div class="stat-label">Total Products</div></div>
                <div class="stat-card"><div class="stat-number">${currentPage}</div><div class="stat-label">Current Page</div></div>
                <div class="stat-card"><div class="stat-number">${totalPages}</div><div class="stat-label">Total Pages</div></div>
                <div class="stat-card"><div class="stat-number">${fn:length(listProducts)}</div><div class="stat-label">Products on Page</div></div>
            </div>

            <!-- Products Grid -->
            <c:choose>
                <c:when test="${not empty listProducts}">
                    <div class="products-grid">
                        <c:forEach var="product" items="${listProducts}">
                            <div class="product-card">
                                <div class="product-image">
                                    <c:choose>
                                        <c:when test="${not empty product.thunbnailImg}">
                                            <img src="${product.thunbnailImg}" alt="${product.name}" style="width: 100%; height: 100%; object-fit: cover;">
                                        </c:when>
                                        <c:otherwise>No Image</c:otherwise>
                                    </c:choose>
                                </div>
                                <div class="product-info">
                                    <div class="product-name">${product.name}</div>
                                    <div class="product-description">
                                        <c:choose>
                                            <c:when test="${fn:length(product.descriptionSummary) > 100}">
                                                ${fn:substring(product.descriptionSummary, 0, 100)}...
                                            </c:when>
                                            <c:otherwise>${product.descriptionSummary}</c:otherwise>
                                        </c:choose>
                                    </div>
                                    <div class="product-meta">
                                        <span>ID: ${product.productID}</span>
                                        <span><fmt:formatDate value="${product.importDate}" pattern="dd/MM/yyyy"/></span>
                                    </div>
                                    <div class="product-actions">
                                        <a href="${pageContext.request.contextPath}/ProductOwnerServlet?action=edit&id=${product.productID}" class="btn btn-edit">Edit</a>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="no-products">
                        <h3>No products found</h3>
                        <p>Try adjusting your filters or add some products to get started.</p>
                        <br>
                        <a href="${pageContext.request.contextPath}/ProductOwnerServlet?action=create" class="add-product-btn">
                            + Add Your First Product
                        </a>
                    </div>
                </c:otherwise>
            </c:choose>

            <!-- Pagination -->
            <c:if test="${totalPages > 1}">
                <div class="pagination">
                    <c:if test="${currentPage > 1}">
                        <a href="?page=1&sort=${sortParam}&category=${param.category}&search=${param.search}">&laquo; First</a>
                        <a href="?page=${currentPage-1}&sort=${sortParam}&category=${param.category}&search=${param.search}">&lsaquo; Previous</a>
                    </c:if>

                    <c:forEach var="i" begin="${currentPage-2 < 1 ? 1 : currentPage-2}" end="${currentPage+2 > totalPages ? totalPages : currentPage+2}">
                        <c:choose>
                            <c:when test="${i == currentPage}">
                                <span class="current">${i}</span>
                            </c:when>
                            <c:otherwise>
                                <a href="?page=${i}&sort=${sortParam}&category=${param.category}&search=${param.search}">${i}</a>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>

                    <c:if test="${currentPage < totalPages}">
                        <a href="?page=${currentPage+1}&sort=${sortParam}&category=${param.category}&search=${param.search}">Next &rsaquo;</a>
                        <a href="?page=${totalPages}&sort=${sortParam}&category=${param.category}&search=${param.search}">Last &raquo;</a>
                    </c:if>
                </div>
            </c:if>
        </div>
    </body>
</html>

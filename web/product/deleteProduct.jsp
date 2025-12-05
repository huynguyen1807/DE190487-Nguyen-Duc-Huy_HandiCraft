<%-- 
    Document   : deleteProduct
    Created on : May 30, 2025, 4:02:59 PM
    Author     : doanc
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Confirm Delete Product</title>
        <link rel="stylesheet" href="css/delete.css"/>
    </head>
    <body>
        <div class="container">
            <h1>Confirm Delete Product</h1>

            <%-- Kiểm tra nếu đối tượng 'product' có trong request scope --%>
            <c:if test="${not empty product}">
                <p>Are you sure you want to delete the following product?</p>

                <div class="product-details">
                    <!--<p><strong>ID:</strong> <c:out value="${product.id}"/></p>-->
                    <p><strong>Name:</strong> <c:out value="${product.name}"/></p>
                    <p><strong>Price:</strong> <c:out value="${product.price}"/></p>
                    <p><strong>Description:</strong> <c:out value="${product.description}"/></p> 
                    <p><strong>Stock:</strong> <c:out value="${product.stock}"/></p>
                    <p><strong>Import Date:</strong> <c:out value="${product.importDate}"/></p>
                    <!--<p><strong>Status:</strong> <c:out value="${product.status ? 'Active' : 'Inactive'}"/></p>-->
                </div>

                <div class="button-group">
                    <form action="${pageContext.request.contextPath}/ProductServlet" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="delete"/>
                        <input type="hidden" name="id" value="${product.id}"/>
                        <button type="submit" class="confirm-delete">Confirm Delete</button>
                    </form>
                    <button type="button" class="cancel-delete" onclick="window.location.href='${pageContext.request.contextPath}/ProductServlet';">Cancel</button>
                </div>
            </c:if>
            <%-- Nếu đối tượng 'product' KHÔNG có trong request scope (hoặc rỗng) --%>
            <c:if test="${empty product}">
                <p class="error-message">Product not found or an error occurred.</p>
                <a href="${pageContext.request.contextPath}/ProductServlet" class="cancel-delete">Back to Product List</a>
            </c:if>
        </div>
    </body>
</html>

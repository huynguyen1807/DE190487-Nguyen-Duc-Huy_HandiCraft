<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Add New Product</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/createProduct.css"/>
        <script src="${pageContext.request.contextPath}/js/createProduct.js" defer></script>
    </head>

    <body>
        <div class="container">
            <h1>Add New Product</h1>

            <form action="${pageContext.request.contextPath}/ProductOwnerServlet?action=create"
                  method="post" enctype="multipart/form-data">

                <!-- ========== Product Info ========== -->
                <h3>Product Information</h3>

                <div class="form-group">
                    <label for="name">Product Name:</label>
                    <input type="text" id="name" name="name" required/>
                </div>

                <div class="form-group">
                    <label for="descriptionSummary">Short Description:</label>
                    <input type="text" id="descriptionSummary" name="descriptionSummary"/>
                </div>

                <div class="form-group">
                    <label for="descriptonDetail">Detailed Description:</label>
                    <textarea id="descriptonDetail" name="descriptonDetail"></textarea>
                </div>

                <div class="form-group">
                    <label for="origin">Origin:</label>
                    <input type="text" id="origin" name="origin"/>
                </div>

                <div class="form-group">
                    <label for="thumbnailImg">Product Image:</label>
                    <input type="file" id="thumbnailImg" name="thumbnailImg" required/>
                </div>

                <div class="form-group">
                    <label for="category">Category:</label>
                    <select name="categoryid" class="filter-input" required>
                        <option value="">-- Select Category --</option>
                        <c:forEach var="cat" items="${categoryList}">
                            <option value="${cat.categoryid}" <c:if test="${param.categoryid == cat.categoryid}">selected</c:if>>
                                ${cat.name}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <!-- ========== Product Detail ========== -->
                <h3>Product Detail</h3>

                <div class="form-group">
                    <label for="size">Size:</label>
                    <select id="size" name="size" required>
                        <option value="">-- Select Size --</option>
                        <option value="Small" <c:if test="${param.size == 'Small'}">selected</c:if>>Small</option>
                        <option value="Medium" <c:if test="${param.size == 'Medium'}">selected</c:if>>Medium</option>
                        <option value="Large" <c:if test="${param.size == 'Large'}">selected</c:if>>Large</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="color">Color:</label>
                        <input type="text" id="color" name="color" required/>
                    </div>

                    <div class="form-group">
                        <label for="stock">Stock Quantity:</label>
                        <input type="number" id="stock" name="stock" min="0" required/>
                    </div>

                    <div class="form-group">
                        <label for="price">Price:</label>
                        <input type="number" id="price" name="price" min="0" step="0.01" required/>
                    </div>

                    <div class="form-group">
                        <label for="status">Status:</label>
                        <select name="status" id="status" required>
                            <option value="true">Active</option>
                            <option value="false">Inactive</option>
                        </select>
                    </div>

                    <!-- ========== Buttons ========== -->
                    <div class="button-group">
                        <button type="submit">Add Product</button>
                        <button type="reset">Reset</button>
                    </div>
                </form>

                <a href="${pageContext.request.contextPath}/ProductOwnerServlet" class="back-link">Back to Product List</a>
        </div>
    </body>
</html>

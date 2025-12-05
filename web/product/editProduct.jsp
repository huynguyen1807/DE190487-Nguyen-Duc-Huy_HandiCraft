<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Edit Product</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/editProduct.css">
        <script src="${pageContext.request.contextPath}/js/editProduct.js"></script>

    </head>
    <body>

        <div class="container mt-4">
            <h2>Edit Product: ${product.name}</h2>

            <form action="${pageContext.request.contextPath}/ProductOwnerServlet?action=update" method="post" enctype="multipart/form-data">
                <input type="hidden" name="productID" value="${product.productID}"/>

                <div class="row">
                    <div class="col-md-6">
                        <img src="${product.thunbnailImg}" alt="${product.name}" class="img-fluid mb-3" width="400">
                        <div class="mb-3">
                            <label for="thumbnail" class="form-label">Change Thumbnail:</label>
                            <input type="file" class="form-control" id="thumbnail" name="thumbnail">
                        </div>
                    </div>

                    <!-- Product Info -->
                    <div class="col-md-6">
                        <div class="mb-3">
                            <label class="form-label">Product Name:</label>
                            <input type="text" name="name" class="form-control" value="${product.name}" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Description:</label>
                            <textarea name="descriptionDetail" rows="4" class="form-control">${product.descriptonDetail}</textarea>
                        </div>
                    </div>
                </div>

                <hr>
                <h4>Edit Variants (Size - Color - Image)</h4>
                
                <c:forEach var="detail" items="${product.productDetailList}">
                    <div class="border rounded p-3 mb-3">
                        <input type="hidden" name="productDetailID" value="${detail.productDetailID}" />

                        <div class="row align-items-center">
                            <!-- Current Image & Change -->
                            <div class="col-md-3 text-center mb-2">
                                <img src="${detail.productImg}" alt="Detail Image" class="img-thumbnail mb-2" width="120" height="120">
                                <input type="file" name="detailImg-${detail.productDetailID}" class="form-control form-control-sm" accept="image/*">
                            </div>

                            <!-- Size -->
                            <div class="col-md-2 mb-2">
                                <label>Size:</label>
                                <select name="size-${detail.productDetailID}" class="form-select" required>
                                    <option value="Small" ${detail.size == 'Small' ? 'selected' : ''}>Small</option>
                                    <option value="Medium" ${detail.size == 'Medium' ? 'selected' : ''}>Medium</option>
                                    <option value="Large" ${detail.size == 'Large' ? 'selected' : ''}>Large</option>
                                </select>
                            </div>

                            <!-- Color -->
                            <div class="col-md-2 mb-2">
                                <label>Color:</label>
                                <input type="text" name="color-${detail.productDetailID}" class="form-control" value="${detail.color}" required>
                            </div>

                            <!-- Price -->
                            <div class="col-md-2 mb-2">
                                <label>Price (VND):</label>
                                <input type="number" name="price-${detail.productDetailID}" class="form-control" value="${detail.price}" required>
                            </div>

                            <!-- Stock -->
                            <div class="col-md-2 mb-2">
                                <label>Stock:</label>
                                <input type="number" name="stock-${detail.productDetailID}" class="form-control" value="${detail.stock}" required>
                            </div>
                        </div>
                    </div>
                </c:forEach>

                <button type="submit" class="btn btn-success mt-3">Save Changes</button>
                <a href="Products" class="btn btn-secondary mt-3">Cancel</a>
            </form>

            <!-- Show Existing Feedbacks -->
            <div class="mt-5">
                <h4>Customer Feedback</h4>
                <c:forEach items="${productFeedback}" var="feedback">
                    <div class="border p-3 mb-3">
                        <strong>${feedback.userID.username}</strong> -
                        <fmt:formatDate value="${feedback.date}" pattern="MMM dd, yyyy"/>
                        <div class="text-warning">
                            <c:forEach begin="1" end="5" var="i">
                                <c:choose>
                                    <c:when test="${i <= feedback.rating}">&#9733;</c:when>
                                    <c:otherwise>&#9734;</c:otherwise>
                                </c:choose>
                            </c:forEach>
                        </div>
                        <p>${feedback.message}</p>
                    </div>
                </c:forEach>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>

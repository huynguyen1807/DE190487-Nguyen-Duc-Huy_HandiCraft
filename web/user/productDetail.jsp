<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">

        <meta name="viewport" content="width=device-width, initial-scale=1">
        <!-- Bootstrap 5 CDN -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="${pageContext.request.contextPath}/css/proDetail.css" rel="stylesheet">


    </head>
    <body>
        <%@ include file="../header.jsp" %>

        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <c:set var="error" scope="session" value="${null}"/>
        </c:if>

        <div class="container">
            <div class="row product-detail-container">

                <!-- Gallery -->
                <div class="col-md-6">
                    <img id="mainImage" src="${product.thunbnailImg}" alt="${product.name}" class="main-image mb-3" width="400" height="400">

                    <!-- Thumbnails -->
                    <div class="thumbnails d-flex">
                        <c:forEach var="detail" items="${product.productDetailList}">
                            <div class="thumbnail m-2">
                                <img src="${detail.productImg}"
                                     data-img="${detail.productImg}"
                                     onclick="changeMainImage(this)"
                                     style="cursor: pointer;" width="100" height="100">
                            </div>
                        </c:forEach>
                    </div>
                </div>
                <!-- Product Info -->
                <div class="col-md-6">
                    <div class="product-title">${product.name}</div>
                    <div class="col-md-6">
                        <div class="mb-3">
                            <label class="fw-bold d-block mb-2">SELECT SIZE:
                                <span id="clearSize" class="clear-selection" style="display:none;">Clear</span>
                            </label>
                            <div class="size-options">
                                <c:forEach var="size" items="${uniqueSizes}">
                                    <input type="radio"
                                           name="size"
                                           id="size-${size}"
                                           class="d-none size-radio"
                                           value="${size}"
                                           onchange="onSizeChange(this)">
                                    <label for="size-${size}" class="btn btn-outline-dark btn-sm me-2 size-label">
                                        ${size}
                                    </label>
                                </c:forEach>
                            </div>
                        </div>
                        <div class="mb-3">
                            <label class="fw-bold d-block mb-2">SELECT COLOR:
                                <span id="clearColor" class="clear-selection" style="display:none;">Clear</span>
                            </label>
                            <div class="color-options">
                                <c:forEach var="entry" items="${colorDetailMap}">
                                    <c:set var="color" value="${entry.key}" />
                                    <c:set var="detail" value="${entry.value}" />

                                    <div class="d-inline-block text-center me-3 color-option" data-detailid="${detail.productDetailID}">
                                        <input type="radio"
                                               name="color"
                                               id="color-${detail.productDetailID}"
                                               class="d-none color-radio"
                                               value="${color}"
                                               data-color="${color}"
                                               data-detailid="${detail.productDetailID}"
                                               data-img="${detail.productImg}"
                                               onchange="onColorChange(this)">

                                        <label for="color-${detail.productDetailID}" class="color-swatch"
                                               style="background-color: ${color != null ? color : '#ccc'};"></label>

                                        <div style="font-size: 0.75rem;">${color != null ? color : 'N/A'}</div>
                                        <div style="font-size: 0.75rem;" class="stock-info" id="stock-${detail.productDetailID}">
                                            Stock: ${detail.stock}
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </div>
                    </div>

                    <div class="d-flex align-items-center mb-3 quantity-price">
                        <div class="me-4">
                            <label class="fw-bold">QUANTITY</label><br>
                            <button class="btn btn-outline-secondary btn-sm quantity-btn minus-btn" onclick="updateQuantity(-1)" disabled>-</button>
                            <input type="number" id="quantity" value="1" min="1" max="1" onchange="validateQuantity()">
                            <button class="btn btn-outline-secondary btn-sm quantity-btn plus-btn" onclick="updateQuantity(1)">+</button>
                        </div>
                        <div>
                            <label class="fw-bold">PRICE TOTAL</label><br>
                            <span class="fs-4 fw-bold" id="totalPrice">$ 0.00</span>
                        </div>
                    </div>
                    <div class="action-buttons mt-4">
                        <button class="btn btn-dark btn-lg me-2 add-to-cart" 
                                style="background-color: #1a2233; padding: 12px 24px;"
                                onclick="addToCart()">
                            <i class="bi bi-cart-plus"></i> Add to Cart
                        </button>
                    </div>
                </div>
            </div>

            <!-- Tabs for Description and Reviews -->
            <ul class="nav nav-tabs mt-5" id="myTab" role="tablist">
                <li class="nav-item" role="presentation">
                    <button class="nav-link active" id="desc-tab" data-bs-toggle="tab" data-bs-target="#desc" type="button" role="tab">DESCRIPTION</button>
                </li>
                <li class="nav-item" role="presentation">
                    <button class="nav-link" id="reviews-tab" data-bs-toggle="tab" data-bs-target="#reviews" type="button" role="tab">REVIEWS</button>
                </li>
            </ul>
            <div class="tab-content bg-white p-4 rounded-bottom" id="myTabContent">
                <div class="tab-pane fade show active" id="desc" role="tabpanel">
                    <p>
                        ${product.descriptonDetail}
                    </p>
                </div>
                <div class="tab-pane fade" id="reviews" role="tabpanel">
                    <div class="reviews-section">
                        <h4 class="mb-4">Customers Feedback</h4>
                        <div class="rating-summary mb-4">
                            <div>
                                <span class="display-4">
                                    <fmt:formatNumber value="${averageRating}" pattern="#0.00" />
                                </span>
                                <br>
                                <span class="text-warning">
                                    <c:forEach begin="1" end="5" var="i">
                                        <c:choose>
                                            <c:when test="${i <= averageRating}">
                                                &#9733; 
                                            </c:when>
                                            <c:otherwise>
                                                &#9734; 
                                            </c:otherwise>
                                        </c:choose>
                                    </c:forEach>
                                </span><br>
                                <small>${feedbackCount} Reviews</small>
                            </div>
                            <div class="flex-grow-1">
                                <c:forEach begin="0" end="4" var="i">
                                    <c:set var="ratingValue" value="${5 - i}" />
                                    <c:set var="arrayIndex" value="${ratingValue - 1}" /> 
                                    <div class="d-flex align-items-center mb-1">
                                        <div class="flex-grow-1 me-2">
                                            <div class="progress">
                                                <div class="progress-bar bg-success"
                                                     style="width: ${feedbackCount > 0 ? (ratingCounts[arrayIndex] * 1.0 / feedbackCount) * 100 : 0}%">
                                                </div>
                                            </div>
                                        </div>
                                        <span>
                                            ${ratingCounts[arrayIndex]} (${feedbackCount > 0 ? Math.round((ratingCounts[arrayIndex] * 1.0 / feedbackCount) * 100) : 0}%)
                                        </span>
                                    </div>
                                </c:forEach>
                            </div>
                        </div>
                    </div>

                    <div id="product-reviews-section">
                        <c:forEach items="${productFeedback}" var="feedback">
                            <div class="review d-flex align-items-start mb-3">
                                <div class="avatar me-3">
                                    ${fn:substring(feedback.userID.username, 0, 1)}
                                </div>
                                <div>
                                    <strong>${feedback.userID.username}</strong>
                                    <span class="text-muted small ms-2">
                                        <fmt:formatDate value="${feedback.date}" pattern="MMM dd, yyyy"/>
                                    </span><br>
                                    <span class="text-warning">
                                        <c:forEach begin="1" end="5" var="i">
                                            <c:choose>
                                                <c:when test="${i <= feedback.rating}">&#9733;</c:when>
                                                <c:otherwise>&#9734;</c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </span>
                                    <div class="fw-bold">${feedback.productID.name != null ? feedback.productID.name : 'Great Product'}</div>
                                    <div>${feedback.message}</div>
                                    <div class="mt-1">
                                        <a href="#" class="like-review" data-feedback-id="${feedback.feedbackID}">Like</a> ·
                                        <a href="#" class="reply-review">Reply</a>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>

                        <c:if test="${totalPages > 1}">
                            <nav aria-label="Page navigation for reviews">
                                <ul class="pagination justify-content-center">
                                    <li class="page-item <c:if test="${currentPage == 1}">disabled</c:if>">
                                            <a class="page-link" 
                                               href="ProductDetailServlet?id=${product.productID}&page=${currentPage - 1}#reviews" 
                                            aria-label="Previous">
                                            <span aria-hidden="true">&laquo;</span>
                                        </a>
                                    </li>

                                    <c:forEach begin="1" end="${totalPages}" var="i">
                                        <li class="page-item <c:if test="${i == currentPage}">active</c:if>">
                                                <a class="page-link" 
                                                   href="ProductDetailServlet?id=${product.productID}&page=${i}#reviews">
                                                ${i}
                                            </a>
                                        </li>
                                    </c:forEach>

                                    <li class="page-item <c:if test="${currentPage == totalPages}">disabled</c:if>">
                                            <a class="page-link" 
                                               href="ProductDetailServlet?id=${product.productID}&page=${currentPage + 1}#reviews" 
                                            aria-label="Next">
                                            <span aria-hidden="true">&raquo;</span>
                                        </a>
                                    </li>
                                </ul>
                            </nav>
                        </c:if>
                    </div>
                    <!-- Write a Review -->
                    <div class="write-review mt-5">
                        <h5>Write a Review</h5>
                        <form action="ProductDetailServlet" method="post">
                            <input type="hidden" name="productID" value="${product.productID}" />
                            <!-- Star Rating -->
                            <div class="mb-3">
                                <label class="form-label d-block">Your Rating:</label>
                                <div class="star-rating" id="star-rating">
                                    <input type="hidden" name="rating" id="ratingValue" required>
                                    <span class="star" data-value="1">&#9733;</span>
                                    <span class="star" data-value="2">&#9733;</span>
                                    <span class="star" data-value="3">&#9733;</span>
                                    <span class="star" data-value="4">&#9733;</span>
                                    <span class="star" data-value="5">&#9733;</span>
                                </div>
                            </div>

                            <!-- Review Message -->
                            <div class="mb-3">
                                <label for="message" class="form-label">Your Review</label>
                                <textarea id="message" name="message" class="form-control" rows="3"
                                          placeholder="Write your review here..." required></textarea>
                            </div>

                            <!-- Submit Button -->
                            <button type="submit" class="btn btn-primary">Submit</button>
                        </form>
                    </div>
                </div>
            </div>

            <!-- Related Products -->
            <c:if test="${not empty relatedRecommendations}">
                <section class="products-section mt-5">
                    <h4 class="mb-3">Recommended Products for You</h4>
                    <div class="product-grid">
                        <c:forEach var="product" items="${relatedRecommendations}">
                            <div class="product-card">
                                <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                                    <img src="${product.thunbnailImg}" alt="${product.name}" class="product-thumbnail" />
                                    <div class="product-info">
                                        <h5 class="product-name">${product.name}</h5>
                                        <p class="product-summary">${product.descriptionSummary}</p>
                                    </div>
                                </a>
                            </div>
                        </c:forEach>
                    </div>
                </section>
            </c:if>
        </div>
        <div>
            <a href="chat" class="chat-btn">Chat with AI</a>
        </div> 
        <!-- Bootstrap 5 JS Bundle -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script>
                                    // Product details from backend
                                    const productDetails = [
            <c:forEach var="detail" items="${product.productDetailList}" varStatus="loop">
                                    {
                                    productDetailID: ${detail.productDetailID},
                                            size: "${detail.size}",
                                            color: "${detail.color}",
                                            stock: ${detail.stock},
                                            price: ${detail.price},
                                            img: "${detail.productImg}"
                                    }<c:if test="${!loop.last}">,</c:if>
            </c:forEach>
                                    ];

                                    const defaultImage = '${product.thunbnailImg}';
                                    let selectedSize = null;
                                    let selectedColor = null;
                                    let currentPrice = 0;
                                    let currentStock = 0;
                                    let selectedDetailId = null;
                                    let selectionLocked = false;

                                    // Change main image when a thumbnail is clicked
                                    function changeMainImage(element) {
                                        const mainImage = document.getElementById("mainImage");
                                        const newSrc = element.dataset.img || element.getAttribute('data-img');
                                        if (newSrc) {
                                            mainImage.src = newSrc;
                                        }
                                    }

                                    // Clear all selections
                                    function clearAllSelections() {
                                        document.querySelectorAll('.size-radio').forEach(radio => {
                                            radio.checked = false;
                                        });
                                        document.querySelectorAll('.size-label').forEach(label => {
                                            label.classList.remove('active');
                                        });
                                        document.querySelectorAll('.color-radio').forEach(radio => {
                                            radio.checked = false;
                                        });

                                        selectedSize = null;
                                        selectedColor = null;
                                        selectionLocked = false;

                                        document.getElementById('clearSize').style.display = 'none';
                                        document.getElementById('clearColor').style.display = 'none';
                                        document.getElementById("mainImage").src = defaultImage;

                                        // Enable all options
                                        document.querySelectorAll('.color-option').forEach(option => {
                                            option.classList.remove('disabled');
                                            const radio = option.querySelector('.color-radio');
                                            radio.disabled = false;
                                        });

                                        document.querySelectorAll('.size-radio').forEach(radio => {
                                            radio.disabled = false;
                                            radio.nextElementSibling.classList.remove('disabled');
                                        });

                                        // Reset quantity and price
                                        currentStock = 0;
                                        currentPrice = 0;
                                        document.getElementById('quantity').max = 0;
                                        document.getElementById('quantity').value = 0;
                                        updateButtonStates();
                                        updateTotalPrice();
                                    }

                                    // When size changes
                                    function onSizeChange(sizeRadio) {
                                        if (selectionLocked)
                                            return;

                                        selectedSize = sizeRadio.checked ? sizeRadio.value : null;
                                        document.getElementById('clearSize').style.display = selectedSize ? 'inline' : 'none';

                                        // Highlight selected size
                                        document.querySelectorAll('.size-label').forEach(label => {
                                            label.classList.remove('active');
                                        });

                                        if (sizeRadio.checked) {
                                            sizeRadio.nextElementSibling.classList.add('active');
                                        }

                                        updateVariantSelection();
                                    }

                                    // When color changes
                                    function onColorChange(colorRadio) {
                                        if (selectionLocked)
                                            return;

                                        selectedColor = colorRadio.checked ? colorRadio.dataset.color : null;
                                        document.getElementById('clearColor').style.display = selectedColor ? 'inline' : 'none';

                                        if (colorRadio.checked) {
                                            changeMainImage(colorRadio);
                                        }

                                        updateVariantSelection();
                                    }

                                    // Find and update the selected variant
                                    function updateVariantSelection() {
                                        if (selectedSize && selectedColor) {
                                            // Lock the selection
                                            selectionLocked = true;

                                            // Disable all other options
                                            document.querySelectorAll('.size-radio').forEach(radio => {
                                                if (radio.value !== selectedSize) {
                                                    radio.disabled = true;
                                                    radio.nextElementSibling.classList.add('disabled');
                                                }
                                            });

                                            document.querySelectorAll('.color-option').forEach(option => {
                                                const colorRadio = option.querySelector('.color-radio');
                                                if (colorRadio.dataset.color !== selectedColor) {
                                                    option.classList.add('disabled');
                                                    colorRadio.disabled = true;
                                                }
                                            });

                                            // Find the matching variant
                                            const selectedDetail = productDetails.find(detail => {
                                                return detail.size === selectedSize && detail.color === selectedColor;
                                            });

                                            if (selectedDetail) {
                                                updateStockInfo(selectedDetail.productDetailID);
                                            }
                                        } else {
                                            // If not both selected, enable appropriate options
                                            selectionLocked = false;

                                            // Enable all options first
                                            document.querySelectorAll('.color-option').forEach(option => {
                                                option.classList.remove('disabled');
                                                const radio = option.querySelector('.color-radio');
                                                radio.disabled = false;
                                            });

                                            document.querySelectorAll('.size-radio').forEach(radio => {
                                                radio.disabled = false;
                                                radio.nextElementSibling.classList.remove('disabled');
                                            });

                                            // If size is selected, filter colors
                                            if (selectedSize) {
                                                const availableColors = new Set();
                                                productDetails.forEach(detail => {
                                                    if (detail.size === selectedSize) {
                                                        availableColors.add(detail.color);
                                                    }
                                                });

                                                document.querySelectorAll('.color-option').forEach(option => {
                                                    const colorRadio = option.querySelector('.color-radio');
                                                    const colorValue = colorRadio.dataset.color;
                                                    if (!availableColors.has(colorValue)) {
                                                        option.classList.add('disabled');
                                                        colorRadio.disabled = true;
                                                    }
                                                });
                                            }
                                            // If color is selected, filter sizes
                                            else if (selectedColor) {
                                                const availableSizes = new Set();
                                                productDetails.forEach(detail => {
                                                    if (detail.color === selectedColor) {
                                                        availableSizes.add(detail.size);
                                                    }
                                                });

                                                document.querySelectorAll('.size-radio').forEach(radio => {
                                                    const sizeValue = radio.value;
                                                    if (!availableSizes.has(sizeValue)) {
                                                        radio.disabled = true;
                                                        radio.nextElementSibling.classList.add('disabled');
                                                    }
                                                });
                                            }
                                        }
                                    }

                                    // Update stock and price when variant selection changes
                                    function updateStockInfo(detailId) {
                                        selectedDetailId = detailId;
                                        const selectedDetail = productDetails.find(detail => detail.productDetailID == detailId);

                                        if (selectedDetail) {
                                            currentStock = selectedDetail.stock;
                                            currentPrice = selectedDetail.price;

                                            // Update quantity input
                                            const quantityInput = document.getElementById('quantity');
                                            if (parseInt(quantityInput.value) > currentStock) {
                                                quantityInput.value = currentStock;
                                            }
                                            quantityInput.max = currentStock;

                                            updateButtonStates();
                                            updateTotalPrice();
                                        }
                                    }

                                    // Update quantity with + and - buttons
                                    function updateQuantity(change) {
                                        const quantityInput = document.getElementById('quantity');
                                        let newQuantity = parseInt(quantityInput.value) + change;
                                        newQuantity = Math.max(1, Math.min(newQuantity, currentStock));
                                        quantityInput.value = newQuantity;
                                        updateTotalPrice();
                                        updateButtonStates();
                                    }

                                    // Validate manually entered quantity
                                    function validateQuantity() {
                                        const quantityInput = document.getElementById('quantity');
                                        let quantity = parseInt(quantityInput.value);
                                        if (isNaN(quantity)) {
                                            quantity = 1;
                                        }
                                        quantity = Math.max(1, Math.min(quantity, currentStock));
                                        quantityInput.value = quantity;
                                        updateTotalPrice();
                                        updateButtonStates();
                                    }

                                    // Update the displayed total price
                                    function updateTotalPrice() {
                                        const quantity = parseInt(document.getElementById('quantity').value);
                                        const total = quantity * currentPrice;
                                        document.getElementById('totalPrice').textContent = '$ ' + total.toFixed(2);
                                    }

                                    // Update button disabled states
                                    function updateButtonStates() {
                                        const quantity = parseInt(document.getElementById('quantity').value);
                                        document.querySelector('.minus-btn').disabled = quantity <= 1;
                                        document.querySelector('.plus-btn').disabled = quantity >= currentStock;
                                    }

                                    // Initialize
                                    document.addEventListener('DOMContentLoaded', function () {
                                        // Start with no selection
                                        currentPrice = 0;
                                        currentStock = 0;
                                        document.getElementById('quantity').value = 0;
                                        document.getElementById('quantity').max = 0;

                                        updateTotalPrice();
                                        updateButtonStates();

                                        // Set up clear button (combining both clear functions)
                                        document.getElementById('clearSize').addEventListener('click', clearAllSelections);
                                        document.getElementById('clearColor').addEventListener('click', clearAllSelections);

                                        // Enable all options initially
                                        document.querySelectorAll('.color-option').forEach(option => {
                                            option.classList.remove('disabled');
                                            const radio = option.querySelector('.color-radio');
                                            radio.disabled = false;
                                        });

                                        document.querySelectorAll('.size-radio').forEach(radio => {
                                            radio.disabled = false;
                                            radio.nextElementSibling.classList.remove('disabled');
                                        });
                                    });
        </script>
        <script>
            function addToCart() {
                if (!selectedSize || !selectedColor) {
                    showToast("Please select both size and color before adding to cart", 'warning');
                    return;
                }

                const quantity = parseInt(document.getElementById('quantity').value);
                const selectedDetail = productDetails.find(detail => detail.productDetailID == selectedDetailId);

                if (!selectedDetail) {
                    showToast("Selected product variant not found", 'error');
                    return;
                }

                // Create a hidden form and submit it
                const form = document.createElement('form');
                form.method = 'POST';
                form.action = 'CartServlet';

                // Add hidden inputs
                function addInput(name, value) {
                    const input = document.createElement('input');
                    input.type = 'hidden';
                    input.name = name;
                    input.value = value;
                    form.appendChild(input);
                }

                addInput('action', 'add');
                addInput('productId', ${product.productID});
                addInput('detailId', selectedDetailId);
                addInput('quantity', quantity);
                addInput('size', selectedSize);
                addInput('color', selectedColor);
                addInput('price', selectedDetail.price);

                document.body.appendChild(form);
                form.submit();
            }
        </script>
        <script>
            document.addEventListener('DOMContentLoaded', function () {
                // Check if URL has #reviews (e.g., after pagination click)
                if (window.location.hash === '#reviews') {
                    // Activate the Reviews tab
                    const reviewTab = document.querySelector('[data-bs-target="#reviews"]');
                    if (reviewTab) {
                        // Use Bootstrap's Tab API to show the Reviews tab
                        const bsTab = new bootstrap.Tab(reviewTab);
                        bsTab.show();
                    }
                }
            });
            document.addEventListener('DOMContentLoaded', function () {
                const stars = document.querySelectorAll('.star-rating .star');
                const ratingInput = document.getElementById('ratingValue');

                stars.forEach((star, index) => {
                    // Hover effect
                    star.addEventListener('mouseenter', () => {
                        stars.forEach((s, i) => {
                            s.classList.toggle('hovered', i <= index);
                        });
                    });

                    // Remove hover when mouse leaves
                    star.addEventListener('mouseleave', () => {
                        stars.forEach((s) => s.classList.remove('hovered'));
                    });

                    // Click to select rating
                    star.addEventListener('click', () => {
                        const selectedRating = index + 1;
                        ratingInput.value = selectedRating;

                        stars.forEach((s, i) => {
                            s.classList.toggle('selected', i < selectedRating);
                        });
                    });
                });
            });
        </script>

        <%@ include file="../footer.jsp" %>
    </body>
</html>

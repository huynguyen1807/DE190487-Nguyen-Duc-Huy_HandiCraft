<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">

    <head>

        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Handicraft Shop</title>
        <link rel="stylesheet" type="text/css" href="css/home.css">
        <!-- Link Font Awesome for icons -->
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">


    </head>

    <body>
        <!-- HEADER -->
        <header class="hc-header">
            <div class="hc-header-content">
                <!-- Search + Logo (trung tâm) -->
                <div class="hc-search-logo">
                    <form action="${pageContext.request.contextPath}/Products" method="get" style="position: relative;">
                        <div class="hc-search-bar">
                            <i class="fa fa-search"></i>
                            <input type="text" name="keyword" id="searchInput" placeholder="What are you looking for?" autocomplete="off">
                            <div id="suggestionBox" class="suggestion-box"></div>
                        </div>
                    </form>
                    <script>
                        const contextPath = "${pageContext.request.contextPath}";
                    </script>

                    <script>
                        document.addEventListener("DOMContentLoaded", function () {
                            const input = document.getElementById("searchInput");
                            const box = document.getElementById("suggestionBox");

                            input.addEventListener("input", function () {
                                const query = input.value.trim();
                                if (query.length === 0) {
                                    box.style.display = "none";
                                    return;
                                }

                                fetch(contextPath + "/SearchSuggestionServlet?query=" + encodeURIComponent(query))
                                        .then(res => res.json())
                                        .then(data => {
                                            box.innerHTML = "";
                                            if (data.length > 0) {
                                                const maxToShow = 5;
                                                const limited = data.slice(0, maxToShow);

                                                limited.forEach(item => {
                                                    const div = document.createElement("div");
                                                    div.className = "suggestion-item";
                                                    div.textContent = item;
                                                    div.onclick = function () {
                                                        input.value = item;
                                                        document.getElementById("searchForm").submit();
                                                    };
                                                    box.appendChild(div);
                                                });

                                                if (data.length > maxToShow) {
                                                    const moreBtn = document.createElement("div");
                                                    moreBtn.className = "suggestion-more";
                                                    moreBtn.textContent = "More...";
                                                    moreBtn.onclick = function () {
                                                        box.innerHTML = "";
                                                        data.slice(0, 10).forEach(item => {
                                                            const div = document.createElement("div");
                                                            div.className = "suggestion-item";
                                                            div.textContent = item;
                                                            div.onclick = function () {
                                                                input.value = item;
                                                                document.getElementById("searchForm").submit();
                                                            };
                                                            box.appendChild(div);
                                                        });
                                                        box.style.display = "block"; // <== thêm dòng này để hiện lại box
                                                    };
                                                    box.appendChild(moreBtn);
                                                }

                                                box.style.display = "block";
                                            } else {
                                                box.style.display = "none";
                                            }
                                        });
                            });

                            document.addEventListener("click", function (e) {
                                if (!box.contains(e.target) && e.target !== input) {
                                    box.style.display = "none";
                                }
                            });
                        });
                    </script>
                    <div class="hc-logo">HandiCraft</div>
                </div>
                <!-- Top right (region, user, heart, cart) -->
                <div class="hc-header-right">
                    <div class="hc-region-select">
                        <img src="https://flagcdn.com/vn.svg" alt="VN" class="hc-flag">
                        <span class="selected-region-text">Viet Nam (VND dong)</span>
                        <i class="fa fa-chevron-down"></i>
                        <div class="hc-region-dropdown">

                            <a href="#" class="hc-region-option">
                                <img src="https://flagcdn.com/in.svg" alt="IN" class="hc-flag"> India (INR r)
                            </a>
                            <a href="#" class="hc-region-option">
                                <img src="https://flagcdn.com/us.svg" alt="US" class="hc-flag"> USA (USD $)
                            </a>
                            <a href="#" class="hc-region-option">
                                <img src="https://flagcdn.com/gb.svg" alt="UK" class="hc-flag"> UK (GBP £)
                            </a>
                        </div>
                    </div>
                    <a href="${pageContext.request.contextPath}/user/user.jsp" class="hc-icon-btn"><i class="fa-regular fa-user"></i></a>
                    <a href="${pageContext.request.contextPath}/UserServlet?action=wishlist" class="hc-icon-btn"><i class="fa-regular fa-heart"></i></a>
                    <a href="cart" class="hc-icon-btn hc-cart"><i class="fa-solid fa-cart-plus"></i><span class="hc-cart-badge"></span></a>
                    <a href="${pageContext.request.contextPath}/LogoutServlet" class="hc-icon-btn" title="Logout">
                        <i class="fa-solid fa-arrow-right-from-bracket"></i>
                    </a>
                </div>
            </div>
            <!-- NAVIGATION -->
            <nav class="hc-nav" style="justify-content: center;">
                <a href="home">Home</a>
                <a href="Products">Product</a>
                <a href="#">Best Seller</a>
                <a href="#">Categories</a>
                <a href="contact">Contact</a>
                <a href="faq">FAQ</a>
                <a href="cart">Cart</a>
                <a href="${pageContext.request.contextPath}/chatWithShop">Chat</a>
                <a href="${pageContext.request.contextPath}/learning">Learning</a>
            </nav>
        </header>

        <!-- BANNER (slider, promotion) -->
        <!-- BANNER (slider) -->
        <section class="hc-banner-slider">
            <div class="banner-slide active">
                <img src="https://img.freepik.com/free-vector/vintage-craft-youtube-channel-art_23-2148888980.jpg?t=st=1751353340~exp=1751356940~hmac=f322cb819abf75c52391e8b7040930318d109dc253a635f99a312d57174a519a&w=1380" alt="Handicraft Banner" class="banner-img">
                <!-- N?u mu?n có mô t? cho banner này, thêm vào ?ây -->
            </div>
            <div class="banner-slide">
                <img src="https://images.unsplash.com/photo-1465101046530-73398c7f28ca?auto=format&fit=crop&w=1500&q=80" alt="Banner" class="banner-img">
                <div class="banner-desc">
                    <h1>Handmade Season - Big Promotion</h1>
                    <p>Enter code <b>CRAFT2025</b> to get 20% off on all priority orders!</p>
                </div>
            </div>
            <button class="hc-banner-arrow hc-banner-arrow-left"><i class="fa fa-chevron-left"></i></button>
            <button class="hc-banner-arrow hc-banner-arrow-right"><i class="fa fa-chevron-right"></i></button>
        </section>
        <!-- ... (ph?n còn l?i) -->

        <!-- Icon categories -->

        <section class="icon-categories">
            <div class="icon-item">
                <img src="https://s.alicdn.com/@sc04/kf/Hb5201acab0e04ac38af1657f80835674f.png_720x720q50.jpg7"
                     alt="Water Fountains">
                <span>Handmade Fashion</span>
            </div>
            <div class="icon-item">
                <img src="https://s.alicdn.com/@sc04/kf/Ha0896110bd6e4b7fb6cedf3f6abe459dd.jpg_720x720q50.jpg" alt="Buddha Idols">
                <span>Handmade Household Items</span>
            </div>
            <div class="icon-item">
                <img src="https://s.alicdn.com/@sc04/kf/H002265185e594e7986c3b4e540ccca79U.png_720x720q50.jpg"
                     alt="Pendulum Clocks">
                <span>Handmade Toys</span>
            </div>
            <div class="icon-item">
                <img src="https://s.alicdn.com/@sc04/kf/H1e6eb1860bbe4d9f8d4a7a10de06ff10l.jpg_720x720q50.jpg" alt="Wall Hangings">
                <span>Handmade Couple Gifts</span>
            </div>
            <div class="icon-item">
                <img src="https://bizweb.dktcdn.net/thumb/large/100/410/292/articles/db.jpg?v=1640186982717"
                     alt="Buddha Paintings">
                <span>.....</span>
            </div>
        </section>







        <!-- Best-selling (Large Categories) - Auto Slide -->
        <section class="products-section">
            <h2>Best-Selling Products</h2>
            <div id="bestSellers" class="product-grid">
                <c:forEach var="entry" items="${bestSellersMap}">
                    <c:set var="product" value="${entry.key}" />
                    <c:set var="totalSold" value="${entry.value}" />

                    <div class="product-card">
                        <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                            <img src="${product.thunbnailImg}" alt="${product.name}" class="product-thumbnail" />
                        </a>

                        <div class="product-info">
                            <h5>
                                <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                                    ${product.name} (ID: ${product.productID})
                                </a>
                            </h5>
                            <p><strong>Sold:</strong> ${totalSold}</p>
                            <p>${product.descriptionSummary}</p>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </section>




        <!-- Popular Products - Show More -->
        <section class="products-section">
            <h2>Popular Products</h2>
            <div id="popularProducts" class="product-grid">
                <c:forEach var="entry" items="${recommendationsMap}">
                    <c:set var="product" value="${entry.key}" />
                    <c:set var="avgRating" value="${entry.value}" />

                    <div class="product-card">
                        <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                            <img src="${product.thunbnailImg}" alt="${product.name}" class="product-thumbnail" />
                        </a>

                        <div class="product-info">
                            <h5>
                                <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                                    ${product.name} (ID: ${product.productID})
                                </a>
                            </h5>
                            <p><strong>Rating:</strong> ${avgRating}</p>
                            <p>${product.descriptionSummary}</p>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </section>

        <!-- Support Features -->
        <section class="support-features">
            <div class="support-item">
                <i class="fa-solid fa-hands-helping"></i>
                <span>Dedicated Support</span>



            </div>
            <div class="support-item">
                <i class="fa-solid fa-right-left"></i>
                <span>Free Exchanges</span>
            </div>
            <div class="support-item">
                <i class="fa-solid fa-check-circle"></i>
                <span>High Safety & Reliability</span>
            </div>
            <div class="support-item">
                <i class="fa-solid fa-gift"></i>
                <span>Attractive Vouchers</span>
            </div>
        </section>
    </section>

    <!-- Banner text/image section -->
    <section class="kol-section">
        <div class="kol-gallery">
            <img class="kol-img" src="https://cdn.tcdulichtphcm.vn/upload/4-2024/images/2024-11-11/1731317465-hnlh3134-copy.jpg" alt="KOL 1"
                 data-quote="I love every product I create."
                 data-desc="Trinh Tran Phuong Tuan - Specialized in crochet art, creating from the heart.">

            <img class="kol-img" src="https://photo.znews.vn/w660/Uploaded/qfssu/2025_06_29/BetterImage_1751171476096.jpeg" alt="KOL 2"
                 data-quote="Handmade is how I tell my story."
                 data-desc="Jack - Passionate about paper art, inspiring creativity.">

            <img class="kol-img" src="https://s1.media.ngoisao.vn/resize_580/news/2025/05/22/jack-bat-ngo-dang-tam-thu-dai-sau-loat-on-ao-noi-ro-mot-dieu-2-ngoisaovn-w1366-h2048.jpg" alt="KOL 3"
                 data-quote="Every item is a part of my memories."
                 data-desc="J97 - Specialized in wooden decor, loves simplicity and delicacy.">

            <img class="kol-img" src="https://media.baoquangninh.vn/upload/image/202308/medium/2114869_1e4c4eb3eb44aa1362885c7d76eb976b.jpg" alt="KOL 4"
                 data-quote="Creativity knows no limits with handmade."
                 data-desc="Meow meow - Specialized in paper decoration, always innovative and unique.">

            <img class="kol-img" src="https://cdn2.tuoitre.vn/thumb_w/480/471584752817336320/2025/6/29/jackdabanh-17511769484731592986990.jpeg" alt="KOL 5"
                 data-quote="I want to spread the value of Vietnamese handmade craftsmanship."
                 data-desc="Dom - Specialized in handmade leather, meticulous in every detail.">

        </div>
        <div class="kol-info">
            <div class="kol-quote" style="font-style:italic;color:#a14e1e;font-size:18px;margin-bottom:8px;"></div>
            <div class="kol-desc" style="color:#68412c;font-size:15px;"></div>
            <h3>Famous Handmade KOLs</h3>
            <p>Outstanding faces inspiring creativity and spreading the value of Vietnamese handmade crafts.</p>
            <b>Follow:</b> <a href="#">@handmadequeen</a> | <a href="#">@nghethuatlen</a> | <a href="#">@decor.moc</a>

            </p>
        </div>
    </section>
    <!-- Recommended for You - Show More -->
    <section class="products-section my-4">
        <h4 class="text-center mb-3">Recommended for You</h4>

        <c:if test="${not empty recommendForUser}">
            <div class="product-grid">
                <c:forEach var="product" items="${recommendForUser}">
                    <div class="product-card">
                        <a href="${pageContext.request.contextPath}/ProductDetailServlet?id=${product.productID}">
                            <img src="${product.thunbnailImg}" alt="${product.name}" />
                        </a>
                        <h6>${product.name}</h6>
                        <p>${product.descriptonDetail}</p>
                    </div>
                </c:forEach>
            </div>
        </c:if>

        <c:if test="${empty recommendForUser}">
            <p class="text-center small text-muted">No recommendations available.</p>
        </c:if>
    </section>


    <!-- Testimonials -->
    <section class="testimonials-section">
        <h2>Testimonials</h2>
        <p class="testimonials-subtitle">Our customers speak for us</p>
        <div class="testimonials-slider">
            <div class="testimonials-slide active">
                <div class="testimonials-grid">
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            Very beautiful product, carefully packaged, fast delivery. I will support again!
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://anhnail.com/wp-content/uploads/2024/10/Hinh-gai-xinh-k8-cute.jpg" alt="Jane Doe">
                            <div>
                                <div class="user-name">Ngoc Anh</div>
                                <div class="user-company">Hanoi</div>
                            </div>
                        </div>
                    </div>
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            Handmade products are very delicate, reasonable prices. The shop provides enthusiastic support, I’m very satisfied!
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/men/32.jpg" alt="Nam Pham">
                            <div>
                                <div class="user-name">Nam Pham</div>
                                <div class="user-company">Ho Chi Minh City</div>
                            </div>
                        </div>
                    </div>
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            I really like the products here, excellent quality, and on-time delivery.
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/women/44.jpg" alt="Linh Dan">
                            <div>
                                <div class="user-name">Linh Dan</div>
                                <div class="user-company">Da Nang</div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <div class="testimonials-slide">
                <div class="testimonials-grid">
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            The shop delivers very quickly, the products match the descriptions, I will recommend to my friends!
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/men/45.jpg" alt="Tuan Anh">
                            <div>
                                <div class="user-name">Tuan Anh</div>
                                <div class="user-company">Binh Duong</div>
                            </div>
                        </div>
                    </div>
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            The packaging is very beautiful, the products are of great quality, I’m very satisfied with the shop's service.
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/women/65.jpg" alt="Mai Hoa">
                            <div>
                                <div class="user-name">Mai Hoa</div>
                                <div class="user-company">Can Tho</div>
                            </div>
                        </div>
                    </div>
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            I ordered as a gift, the recipient really liked it. Thank you so much, shop!
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/men/23.jpg" alt="Huu Phuoc">
                            <div>
                                <div class="user-name">Huu Phuoc</div>
                                <div class="user-company">Nha Trang</div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="testimonials-slide">
                <div class="testimonials-grid">
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            Beautiful products, good prices, fast delivery. I will definitely come back next time!
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/women/55.jpg" alt="Thao My">
                            <div>
                                <div class="user-name">Thao My</div>
                                <div class="user-company">Hue</div>
                            </div>
                        </div>
                    </div>
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            The shop is very reputable, provides dedicated consultation, and the products are exactly as pictured.
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/men/77.jpg" alt="Quoc Bao">
                            <div>
                                <div class="user-name">Quoc Bao</div>
                                <div class="user-company">Vung Tau</div>
                            </div>
                        </div>
                    </div>
                    <div class="testimonial-card">
                        <div class="testimonial-quote">&#10077;</div>
                        <div class="testimonial-text">
                            Handmade products are very beautiful, carefully packaged, thank you so much shop!
                        </div>
                        <div class="testimonial-quote testimonial-quote-right">&#10078;</div>
                        <div class="testimonial-user">
                            <img src="https://randomuser.me/api/portraits/women/81.jpg" alt="Bich Ngoc">
                            <div>
                                <div class="user-name">Bich Ngoc</div>
                                <div class="user-company">Hai Phong</div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <button class="testimonials-arrow testimonials-arrow-left"><i class="fa fa-chevron-left"></i></button>
            <button class="testimonials-arrow testimonials-arrow-right"><i class="fa fa-chevron-right"></i></button>
        </div>
    </section>

    <div>
        <a href="chat" class="chat-btn">Chat with AI</a>
    </div> 
    <!-- Footer -->
    <footer class="footer">
        <div class="footer-top">
            <div class="footer-section">
                <h4>About HandiCraft</h4>
                <p style="color:#f7f3e8;font-size:15px;line-height:1.7;margin-bottom:18px;">
                    HandiCraft is a platform connecting the community who loves handmade, creativity, and uniqueness. We bring quality, meaningful handmade products that inspire creativity to everyone.
                </p>
                <div class="social-icons">
                    <a href=""><i class="fab fa-facebook-f"></i></a>
                    <a href="#"><i class="fab fa-instagram"></i></a>
                    <a href="#"><i class="fab fa-tiktok"></i></a>
                    <a href="#"><i class="fab fa-youtube"></i></a>
                </div>
            </div>
            <div class="footer-section">
                <h4>Customer Support</h4>
                <ul>
                    <li><a href="#">Contact</a></li>
                    <li><a href="#">Return Policy</a></li>
                    <li><a href="#">Privacy Policy</a></li>
                    <li><a href="#">FAQ</a></li>
                    <li><a href="#">Shopping Guide</a></li>
                </ul>
            </div>
            <div class="footer-section">
                <h4>Popular Categories</h4>
                <ul>
                    <li><a href="#">Handmade Decorations</a></li>
                    <li><a href="#">Handmade Fashion</a></li>
                    <li><a href="#">Handmade Household Items</a></li>
                    <li><a href="#">Handmade Toys</a></li>
                    <li><a href="#">Unique Gifts</a></li>
                </ul>
            </div>
            <div class="footer-section">
                <h4>Subscribe to Newsletter</h4>
                <form class="footer-newsletter" autocomplete="off">
                    <input type="email" placeholder="Enter email of you" required>
                    <button class="subscribe-btn" type="submit"><i class="fa fa-paper-plane"></i> Subscribe</button>
                </form>
                <div class="footer-apps">
                    <a href="#"><img src="https://upload.wikimedia.org/wikipedia/commons/9/91/Download_on_the_App_Store_RGB_blk.svg" alt="App Store" class="store-btn"></a>
                    <a href="#"><img src="https://upload.wikimedia.org/wikipedia/commons/7/78/Google_Play_Store_badge_EN.svg" alt="Play Store" class="store-btn"></a>
                </div>
            </div>
        </div>
        <div class="footer-bottom">
            <div class="footer-bottom-content">
                <span>© 2025 HandiCraft. All rights reserved.</span>
                <span class="footer-links">
                    <a href="#">Privacy Policy</a> | <a href="#">Terms of Use</a>
                </span>
            </div>
            <div class="footer-contact">
                <span><i class="fa fa-map-marker-alt"></i> 123 Handmade Street, Creativity District, Da Nang City</span>
                <span><i class="fa fa-phone"></i> 0123 456 789</span>
                <span><i class="fa fa-envelope"></i> support@handicraft.vn</span>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/js/home.js"></script>
    <script>
                        var homeUrl = '${pageContext.request.contextPath}/home.jsp';

                        // Replace current history entry to prevent going back
                        if (window.history.replaceState) {
                            window.history.replaceState(null, null, homeUrl);
                        }

                        // If user clicks back, force redirect to home
                        window.history.pushState(null, null, window.location.href);
                        window.onpopstate = function () {
                            window.location.href = homeUrl;
                        };
    </script>

</body>

</html>
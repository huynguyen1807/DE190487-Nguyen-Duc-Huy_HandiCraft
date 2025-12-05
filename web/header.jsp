
<!-- HEADER -->
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/home.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">

<header class="hc-header">
    <div class="hc-header-content">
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
                                                box.style.display = "block"; // <== thêm dòng này ?? hi?n l?i box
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
            <a href="${pageContext.request.contextPath}/cart" class="hc-icon-btn hc-cart"><i class="fa-solid fa-cart-plus"></i><span class="hc-cart-badge"></span></a>
            <a href="${pageContext.request.contextPath}/LogoutServlet" class="hc-icon-btn" title="Logout">
                <i class="fa-solid fa-arrow-right-from-bracket"></i>
            </a>
        </div>
    </div>
    <nav class="hc-nav" style="justify-content: center;">
        <a href="${pageContext.request.contextPath}/home.jsp">Home</a>
        <a href="${pageContext.request.contextPath}/Products">Product</a>
        <a href="${pageContext.request.contextPath}/home.jsp">Best Seller</a>
        <a href="${pageContext.request.contextPath}/home.jsp">Categories</a>
        <a href="${pageContext.request.contextPath}/contact">Contact</a>
        <a href="${pageContext.request.contextPath}/faq">FAQ</a>
        <a href="${pageContext.request.contextPath}/cart">Cart</a>
        <a href="${pageContext.request.contextPath}/chatWithShop">Chat</a>
        <a href="${pageContext.request.contextPath}/learning">Learning</a>
    </nav>
</header>

<script src="${pageContext.request.contextPath}/js/home.js"></script>

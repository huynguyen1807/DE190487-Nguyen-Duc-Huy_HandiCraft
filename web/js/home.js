    (function () {
        const regionSelect = document.querySelector('.hc-region-select');
        const regionOptions = document.querySelectorAll('.hc-region-option');
        const selectedText = regionSelect.querySelector('.selected-region-text');
        const selectedFlag = regionSelect.querySelector('.hc-flag');

        // Toggle dropdown
        function toggleDropdown(e) {
            e.stopPropagation();
            regionSelect.classList.toggle('open');
        }

        // Handle option selection
        function selectRegion(e) {
            e.preventDefault();
            e.stopPropagation();
            const option = e.currentTarget;

            // Get selected option data
            const newFlag = option.querySelector('.hc-flag').src;
            const newText = option.textContent.trim();

            // Update display
            selectedFlag.src = newFlag;
            selectedText.textContent = newText;

            // Close dropdown
            regionSelect.classList.remove('open');
        }

        // Close when clicking outside
        function closeDropdown(e) {
            if (!regionSelect.contains(e.target)) {
                regionSelect.classList.remove('open');
            }
        }

        // Add event listeners
        if (regionSelect) {
            regionSelect.addEventListener('click', toggleDropdown);
            document.addEventListener('click', closeDropdown);

            // Add click handlers to each option
            regionOptions.forEach(option => {
                option.addEventListener('click', selectRegion);
            });
        }
    })();

    // Banner slider JS
    const slides = document.querySelectorAll('.hc-banner-slider .banner-slide');
    const leftBtn = document.querySelector('.hc-banner-arrow-left');
    const rightBtn = document.querySelector('.hc-banner-arrow-right');
    let current = 0;

    function showSlide(idx) {
        slides.forEach((slide, i) => {
            slide.classList.toggle('active', i === idx);
        });
    }

    leftBtn.addEventListener('click', () => {
        current = (current - 1 + slides.length) % slides.length;
        showSlide(current);
    });

    rightBtn.addEventListener('click', () => {
        current = (current + 1) % slides.length;
        showSlide(current);
    });

    // Optional: Auto slide every 5s
    setInterval(() => {
        current = (current + 1) % slides.length;
        showSlide(current);
    }, 5000);





    // Testimonials slider
    (function () {
        const slides = document.querySelectorAll('.testimonials-slide');
        const left = document.querySelector('.testimonials-arrow-left');
        const right = document.querySelector('.testimonials-arrow-right');
        let idx = 0;
        function show(idxShow) {
            slides.forEach((s, i) => s.classList.toggle('active', i === idxShow));
        }
        if (slides.length > 0 && left && right) {
            show(idx);
            left.addEventListener('click', () => {
                idx = (idx - 1 + slides.length) % slides.length;
                show(idx);
            });
            right.addEventListener('click', () => {
                idx = (idx + 1) % slides.length;
                show(idx);
            });
        }
    })();

// KOL shuffle effect: stack images, show one main, prev/next mờ, auto slide + quote/desc
    const kolImgs = document.querySelectorAll('.kol-gallery .kol-img');
    const kolQuote = document.querySelector('.kol-info .kol-quote');
    const kolDesc = document.querySelector('.kol-info .kol-desc');
    let kolCurrent = 0;
    function updateKolStack() {
        kolImgs.forEach((img, i) => {
            img.classList.remove('active', 'prev', 'next');
            img.style.opacity = '';
            if (i === kolCurrent) {
                img.classList.add('active');
            } else if (i === (kolCurrent - 1 + kolImgs.length) % kolImgs.length) {
                img.classList.add('prev');
            } else if (i === (kolCurrent + 1) % kolImgs.length) {
                img.classList.add('next');
            } else {
                img.classList.remove('active', 'prev', 'next');
                img.style.opacity = 0.2;
            }
        });
        // Hiển thị lời thoại và mô tả riêng cho ảnh hiện tại
        if (kolImgs[kolCurrent]) {
            kolQuote.textContent = kolImgs[kolCurrent].getAttribute('data-quote') || '';
            kolDesc.textContent = kolImgs[kolCurrent].getAttribute('data-desc') || '';
        }
    }
    if (kolImgs.length > 0) {
        updateKolStack();
        setInterval(() => {
            kolCurrent = (kolCurrent + 1) % kolImgs.length;
            updateKolStack();
        }, 1800);
    }
    
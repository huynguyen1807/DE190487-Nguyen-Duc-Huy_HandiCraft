// editProduct.js

document.addEventListener("DOMContentLoaded", function () {
    const thumbnailInput = document.getElementById("thumbnail");
    const previewImage = document.querySelector("img.img-fluid");

    if (thumbnailInput && previewImage) {
        thumbnailInput.addEventListener("change", function () {
            const file = this.files[0];
            if (file) {
                const reader = new FileReader();
                reader.onload = function (e) {
                    previewImage.setAttribute("src", e.target.result);
                };
                reader.readAsDataURL(file);
            }
        });
    }

    // Preview từng ảnh product detail
    const detailImageInputs = document.querySelectorAll("input[type='file'][name^='detailImg-']");
    detailImageInputs.forEach(input => {
        const container = input.closest(".col-md-3");
        const img = container.querySelector("img");

        input.addEventListener("change", function () {
            const file = this.files[0];
            if (file && img) {
                const reader = new FileReader();
                reader.onload = function (e) {
                    img.setAttribute("src", e.target.result);
                };
                reader.readAsDataURL(file);
            }
        });
    });

    // === Form validation ===
    const form = document.querySelector("form");
    form.addEventListener("submit", function (e) {
        let isValid = true;
        const detailBlocks = document.querySelectorAll("div.border.rounded");

        detailBlocks.forEach(block => {
            const priceInput = block.querySelector("input[name^='price-']");
            const stockInput = block.querySelector("input[name^='stock-']");
            const colorInput = block.querySelector("input[name^='color-']");
            const sizeSelect = block.querySelector("select[name^='size-']");

            // Reset class
            [priceInput, stockInput, colorInput, sizeSelect].forEach(input => {
                input.classList.remove("is-invalid");
            });

            const price = parseFloat(priceInput.value);
            const stock = parseInt(stockInput.value);
            const color = colorInput.value.trim();
            const size = sizeSelect.value.trim();

            if (isNaN(price) || price < 0) {
                priceInput.classList.add("is-invalid");
                isValid = false;
            }

            if (isNaN(stock) || stock < 0) {
                stockInput.classList.add("is-invalid");
                isValid = false;
            }

            if (color === "") {
                colorInput.classList.add("is-invalid");
                isValid = false;
            }

            if (size === "") {
                sizeSelect.classList.add("is-invalid");
                isValid = false;
            }
        });

        if (!isValid) {
            e.preventDefault(); // Ngăn submit
            alert("Vui lòng kiểm tra lại các trường: Giá, Kho, Màu sắc, Kích cỡ.");
        }
    });
});

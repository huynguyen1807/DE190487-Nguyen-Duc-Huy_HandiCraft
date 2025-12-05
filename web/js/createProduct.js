/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


// product-form.js

document.addEventListener("DOMContentLoaded", function () {
    const form = document.querySelector("form");

    form.addEventListener("submit", function (e) {
        // Lấy tất cả các trường
        const name = document.getElementById("name").value.trim();
        const summary = document.getElementById("descriptionSummary").value.trim();
        const detail = document.getElementById("descriptonDetail").value.trim();
        const origin = document.getElementById("origin").value.trim();
        const category = document.getElementById("category").value;

        const size = document.getElementById("size").value.trim();
        const color = document.getElementById("color").value.trim();
        const stock = document.getElementById("stock").value;
        const price = document.getElementById("price").value;
        const status = document.getElementById("status").value;

        // Kiểm tra các trường Product
        if (name === "") {
            alert("Product name is required.");
            e.preventDefault();
            return;
        }
        if (summary === "") {
            alert("Short description is required.");
            e.preventDefault();
            return;
        }
        if (detail === "") {
            alert("Detailed description is required.");
            e.preventDefault();
            return;
        }
        if (origin === "") {
            alert("Origin is required.");
            e.preventDefault();
            return;
        }
        if (category === "") {
            alert("Please select a category.");
            e.preventDefault();
            return;
        }

        // Kiểm tra các trường ProductDetail
        if (size === "") {
            alert("Size is required.");
            e.preventDefault();
            return;
        }
        if (color === "") {
            alert("Color is required.");
            e.preventDefault();
            return;
        }
        if (stock === "" || parseInt(stock) < 0) {
            alert("Stock must be 0 or greater.");
            e.preventDefault();
            return;
        }
        if (price === "" || parseFloat(price) <= 0) {
            alert("Price must be greater than 0.");
            e.preventDefault();
            return;
        }
        if (status === "") {
            alert("Please select a status.");
            e.preventDefault();
            return;
        }
    });
});

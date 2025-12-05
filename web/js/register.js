function showError(inputId, message) {
    const errorSpan = document.getElementById(inputId + '-error');
    if (errorSpan) errorSpan.innerText = message;
}

function clearError(inputId) {
    const errorSpan = document.getElementById(inputId + '-error');
    if (errorSpan) errorSpan.innerText = '';
}

// Gắn sự kiện sau khi DOM đã load
window.addEventListener('DOMContentLoaded', function () {
    document.getElementById("username").addEventListener("input", function () {
        const val = this.value;
        if (!validateUsername(val)) {
            showError("username", "Tên đăng nhập từ 5-20 ký tự, chỉ gồm chữ, số và _");
        } else {
            clearError("username");
        }
    });

    document.getElementById("password").addEventListener("input", function () {
        const val = this.value;
        if (!validatePassword(val)) {
            showError("password", "Mật khẩu phải mạnh: 8+ ký tự gồm hoa, thường, số, ký tự đặc biệt.");
        } else {
            clearError("password");
        }
    });

    document.getElementById("idNumber").addEventListener("input", function () {
        const val = this.value;
        if (!validateIDNumber(val)) {
            showError("idNumber", "CMND/CCCD phải là số và có 9 hoặc 12 chữ số.");
        } else {
            clearError("idNumber");
        }
    });

    document.getElementById("email").addEventListener("input", function () {
        const val = this.value;
        if (!validateEmail(val)) {
            showError("email", "Email không hợp lệ.");
        } else {
            clearError("email");
        }
    });

    document.getElementById("phone").addEventListener("input", function () {
        const val = this.value;
        if (!validatePhone(val)) {
            showError("phone", "SĐT phải đúng định dạng 090xxxxxxx, 091xxxxxxx, hoặc (84)+...");
        } else {
            clearError("phone");
        }
    });
});

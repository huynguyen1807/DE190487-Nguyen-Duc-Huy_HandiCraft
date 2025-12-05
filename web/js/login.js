function handleGoogleCredentialResponse(response) {
    const id_token = response.credential;

    // Lấy role được chọn từ radio button
    const selectedRole = document.querySelector('input[name="role"]:checked').value;

    fetch('google-login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            idToken: id_token,
            role: selectedRole
        })
    })
    .then(res => res.json())
    .then(data => {
        if (data.success) {
            // Chuyển hướng sau khi login thành công
            window.location.href = window.location.origin + '/HandiCraft1/UserServlet';
        } else {
            alert("Đăng nhập Google thất bại!");
        }
    })
    .catch(error => {
        console.error("Lỗi khi gửi token:", error);
        alert("Có lỗi xảy ra khi đăng nhập bằng Google.");
    });
}

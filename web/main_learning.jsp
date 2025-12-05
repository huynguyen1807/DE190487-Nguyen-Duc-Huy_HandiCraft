<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Trang chủ</title>...</head>
<body>
    <h1>Khóa học của bạn</h1>
    <h2>Bắt đầu một khóa học mới</h2>
    <form action="${pageContext.request.contextPath}/search-course" method="POST">
        <input type="text" name="query" placeholder="Bạn muốn học làm gì?">
        <button type="submit">Tìm kiếm</button>
    </form>
</body>
</html>
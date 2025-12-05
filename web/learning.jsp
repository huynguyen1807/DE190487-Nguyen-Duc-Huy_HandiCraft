<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="sessionData" value="${sessionScope.learningSession}" />
<html>
<head><title>${sessionData.title}</title>...</head>
<body class="flex">
    <div class="w-2/3">
        <h2>Trợ lý AI</h2>
        <c:forEach var="chat" items="${sessionData.chatHistory}">
            </c:forEach>
        </div>
    <div class="w-1/3">
        <h2>Video đề xuất</h2>
        <c:forEach var="video" items="${sessionData.videos}">
            </c:forEach>
    </div>
</body>
</html>
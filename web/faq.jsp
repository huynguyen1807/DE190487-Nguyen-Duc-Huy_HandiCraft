<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>FAQ</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/faq.css">
    
</head>
<body>
<%@ include file="../header.jsp" %>
<div class="faq-container">
    <c:forEach var="faq" items="${faqList}">
        <div class="faq-item">
            <div class="faq-question" onclick="toggleAnswer(this)">
                ${faq.categoryID.categoryName} - ${faq.question}

            </div>
            <div class="faq-answer">
                ${faq.answer}
            </div>
        </div>
    </c:forEach>
</div>
<%@ include file="../footer.jsp" %>
<script src="${pageContext.request.contextPath}/js/faq.js"></script>
</body>

</html>
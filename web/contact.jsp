<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Contact Us</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/contact.css">
</head>
<body>
<%@ include file="../header.jsp" %>
<div class="contact-section">
    <div class="contact-info">
        <h2>Contact us</h2>
        <p>We're open for any suggestion or just to have a chat</p>
        <p><strong>Address:</strong><br>198 West 21th Street, Suite 721, New York NY 10016</p>
        <p><strong>Email:</strong><br>info@yoursite.com</p>
        <p><strong>Phone:</strong><br>+ 1235 2355 98</p>

        <form action="contact" method="post" id="contactForm">
            <input type="text" name="name" placeholder="Name">
            <div class="error" id="nameError"></div>

            <input type="email" name="email" placeholder="Email">
            <div class="error" id="emailError"></div>

            <input type="text" name="subject" placeholder="Subject">
            <div class="error" id="subjectError"></div>

            <textarea name="message" placeholder="Create a message here"></textarea>
            <div class="error" id="messageError"></div>

            <button type="submit">Send Message</button>
        </form>

        <c:if test="${not empty message}">
            <p style="color: green">${message}</p>
        </c:if>

        <div class="social-links">
            <h4>Follow us here</h4>
            <a href="#">FACEBOOK</a> | <a href="#">TWITTER</a> | <a href="#">INSTAGRAM</a> | <a href="#">DRIBBBLE</a>
        </div>
    </div>

    <div class="contact-image">
        <img src="images/img.jpg" alt="Contact Image">
    </div>
</div>

<%@ include file="../footer.jsp" %>
<script src="${pageContext.request.contextPath}/js/contact-validate.js"></script>
</body>
</html>
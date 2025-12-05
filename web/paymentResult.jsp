<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">

    <head>
        <meta charset="UTF-8">
        <title>Transaction Result</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet"
              href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css"
              integrity="sha512-z3gLpd7yknf1YoNbCzqRKc4qyor8gaKU1qmn+CShxbuBusANI9QpRohGBreCFkKxLhei6S9CQXFEbbKuqLg0DA=="
              crossorigin="anonymous" referrerpolicy="no-referrer" />
        <style>
            body {
                background-color: #f4f4f4;
                font-family: Arial, sans-serif;
                margin: 0;
                padding: 20px;
            }

            section {
                margin-top: 50px;
                text-align: center;
            }

            .btn-home {
                margin-top: 30px;
                padding: 12px 24px;
                font-size: 16px;
                background-color: #007bff;
                color: white;
                text-decoration: none;
                border-radius: 5px;
            }

            .btn-home:hover {
                background-color: #0056b3;
            }

            .result-img {
                width: 120px;
                height: 120px;
                margin-bottom: 20px;
            }
        </style>
    </head>

    <body>

        <section>

            <!-- Success -->
            <c:if test="${transResult}">
                <div>
                    <h3 style="font-weight: bold; color: #28a745;">
                        Transaction Successful!
                        <i class="fas fa-check-circle"></i>
                    </h3>
                    <p style="font-size: 18px; margin-top: 15px;">Our representative will contact you via phone:</p>
                    <strong style="color: red; font-size: 24px;">0383459560</strong>
                </div>
            </c:if>

            <!-- Failure -->
            <c:if test="${transResult == false}">
                <div>
                    <h3 style="font-weight: bold; color: #dc3545;">
                        Transaction Failed!
                    </h3>
                    <p style="font-size: 18px; margin-top: 15px;">Thank you for using our service.</p>
                    <p style="font-size: 18px;">Please contact support for assistance:</p>
                    <strong style="color: red; font-size: 24px;">0383456xxx</strong>
                </div>
            </c:if>

            <!-- Null / Unknown -->
            <c:if test="${transResult == null}">
                <div>
                    <h3 style="font-weight: bold; color: #ffc107;">
                        We have received your order. Please wait while it's being processed.
                    </h3>
                    <p style="font-size: 18px; margin-top: 15px;">Our representative will contact you via phone:</p>
                    <strong style="color: red; font-size: 24px;">0383456xxx</strong>
                </div>
            </c:if>

            <!-- Home Button -->
            <a href="${pageContext.request.contextPath}/home.jsp" class="btn-home">Back to Home</a>
        </section>

        <!-- Prevent Back Button -->
        <script>
            // Prevent user from going back to payment pages
            history.pushState(null, null, location.href);
            window.onpopstate = function () {
                location.href = '<c:url value="/home.jsp" />';
            };
        </script>

    </body>
</html>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product Recommendations</title>
        <style>
            .recommendations {
                white-space: pre-line; /* Preserves line breaks from text */
                font-family: Arial, sans-serif;
                line-height: 1.6;
                padding: 20px;
                background-color: #f9f9f9;
                border-radius: 5px;
            }
        </style>
    </head>
    <body>
        <h1>AI-Powered Recommendations</h1>
        <div class="recommendations">
            ${recommendationText}
        </div>
    </body>
</html>
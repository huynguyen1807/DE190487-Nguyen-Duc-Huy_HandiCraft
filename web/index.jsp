<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>HandiCraft</title>
        <link href="https://fonts.googleapis.com/css2?family=Quicksand&display=swap" rel="stylesheet">
        <script src="js/chat.js" defer></script>
        <style>
            body {
                font-family: 'Quicksand', sans-serif;
                background: #fff6f0;
                margin: 0;
            }
            .main-content {
                display: flex;
                justify-content: center;
                align-items: center;
                min-height: calc(100vh - 120px); /* Adjust based on header/footer height */
            }

            .chat-container {
                background: #ffffff;
                width: 500px; /* Slightly wider container */
                border-radius: 20px;
                box-shadow: 0 4px 20px rgba(255, 145, 0, 0.2);
                padding: 25px;
                border: 2px solid #ffc176;
            }

            h2 {
                text-align: center;
                color: #ff7a00;
                margin-bottom: 20px;
                font-size: 28px;
            }

            #chatbox {
                height: 400px; /* Taller chat box */
                border: 1px solid #ffcc99;
                border-radius: 12px;
                overflow-y: auto;
                padding: 15px;
                background-color: #fff8f1;
                margin-bottom: 15px;
            }

            .msg {
                margin-bottom: 12px;
                padding: 10px;
                border-radius: 12px;
                max-width: 80%;
                line-height: 1.4;
            }

            .msg b {
                display: block;
                margin-bottom: 4px;
            }

            .msg.user {
                background-color: #ffe0c1;
                align-self: flex-end;
                text-align: right;
                margin-left: auto;
            }

            .msg.agent {
                background-color: #ffd1a3;
                align-self: flex-start;
                text-align: left;
                margin-right: auto;
            }

            .input-area {
                display: flex;
                gap: 10px;
            }

            #userInput {
                flex: 1;
                padding: 10px;
                border-radius: 10px;
                border: 1px solid #ffb366;
                font-size: 14px;
            }

            button {
                padding: 10px 15px;
                background-color: #ff7a00;
                color: white;
                border: none;
                border-radius: 10px;
                cursor: pointer;
                font-weight: bold;
                transition: background-color 0.3s;
            }

            button:hover {
                background-color: #e66900;
            }

            .msg strong {
                font-weight: bold;
                color: #d35400;
            }
            .chat-container {
                display: flex;
                flex-direction: column;
                height: calc(100vh - 120px); /* Adjust based on header/footer height */
                max-width: 800px;
                margin: 0 auto;
                padding: 20px;
                box-sizing: border-box;
            }

            /* Chat window styling */
            .chat-window {
                flex: 1;
                overflow-y: auto;
                border: 1px solid #ddd;
                border-radius: 8px;
                padding: 15px;
                margin-bottom: 15px;
                background-color: #f9f9f9;
                min-height: 300px; /* Minimum height before scrolling */
            }

            /* Input area styling */
            .input-area {
                display: flex;
                gap: 10px;
            }

            .input-area input {
                flex: 1;
                padding: 12px;
                border: 1px solid #ddd;
                border-radius: 4px;
                font-size: 16px;
            }

            .input-area button {
                padding: 12px 20px;
                background-color: #5d9cec;
                color: white;
                border: none;
                border-radius: 4px;
                cursor: pointer;
                font-size: 16px;
            }

            /* Responsive adjustments */
            @media (max-width: 600px) {
                .chat-container {
                    height: calc(100vh - 100px);
                    padding: 10px;
                }

                .input-area {
                    flex-direction: column;
                }

                .input-area button {
                    width: 100%;
                }
            }
        </style>
    </head>
    <body>
        <%@ include file="../header.jsp" %>

        <main class="main-content">
            <div class="chat-container">
                <h2>HandiCraft AI</h2>
                <div id="chatbox" class="chat-window"></div>
                <div class="input-area">
                    <input type="text" id="userInput" placeholder="Anything you want to ask about handmade?..." 
                           onkeydown="handleInput(event)" />
                    <button onclick="sendMessage()">Send</button>
                </div>
            </div>
        </main>

        <script>
        </script>
        <%@ include file="footer.jsp" %>
    </body>
</html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Messages, model.Users" %>

<%
    Users currentUser = (Users) session.getAttribute("UserLogin");
    List<Users> chattedOwners = (List<Users>) request.getAttribute("chattedOwners");
    List<Messages> messages = (List<Messages>) request.getAttribute("messages");
    Integer receiverID = (Integer) request.getAttribute("receiverID");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Chat with Store</title>
        <style>
            body {
                font-family: 'Segoe UI', sans-serif;
                margin: 0;
                background-color: #f0f2f5;
            }

            .chat-container {
                display: flex;
                height: 100vh;
                overflow: hidden;
            }

            .sidebar {
                width: 280px;
                background-color: #ffffff;
                border-right: 1px solid #ccc;
                padding: 20px;
                overflow-y: auto;
            }

            .sidebar h3 {
                font-size: 18px;
                margin-bottom: 10px;
                color: #333;
                border-bottom: 1px solid #ddd;
                padding-bottom: 10px;
            }

            .sidebar ul {
                list-style: none;
                padding: 0;
            }

            .sidebar li {
                margin: 10px 0;
            }

            .sidebar a {
                text-decoration: none;
                color: #007bff;
                padding: 8px 12px;
                display: block;
                border-radius: 8px;
                transition: background-color 0.2s;
            }

            .sidebar a:hover {
                background-color: #e9f5ff;
            }

            .chat-box {
                flex: 1;
                display: flex;
                flex-direction: column;
                padding: 20px;
                background-color: #f9fbfc;
            }

            .chat-header {
                font-size: 20px;
                font-weight: 600;
                color: #333;
                padding-bottom: 10px;
                border-bottom: 1px solid #ccc;
                margin-bottom: 15px;
            }

            .messages {
                flex: 1;
                overflow-y: auto;
                padding: 10px;
                display: flex;
                flex-direction: column;
                gap: 12px;
            }

            .message {
                padding: 10px 15px;
                border-radius: 15px;
                max-width: 60%;
                word-wrap: break-word;
                box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
            }

            .self {
                align-self: flex-end;
                background-color: #d1f2eb;
                color: #1d6040;
                text-align: right;
            }

            .other {
                align-self: flex-start;
                background-color: #e2e3e5;
                color: #333;
            }

            .message small {
                display: block;
                font-size: 11px;
                margin-top: 5px;
                color: #666;
            }

            .chat-form {
                display: flex;
                margin-top: 10px;
                gap: 10px;
            }

            .chat-form input[type="text"] {
                flex: 1;
                padding: 10px;
                border-radius: 20px;
                border: 1px solid #ccc;
                font-size: 14px;
            }

            .chat-form button {
                padding: 10px 20px;
                border-radius: 20px;
                border: none;
                background-color: #28a745;
                color: white;
                font-weight: 600;
                cursor: pointer;
                transition: background-color 0.2s;
            }

            .chat-form button:hover {
                background-color: #218838;
            }

            .back-link {
                text-align: center;
                margin-top: 15px;
            }

            .back-link a {
                color: #777;
                text-decoration: none;
                font-size: 14px;
            }

            .back-link a:hover {
                text-decoration: underline;
            }
        </style>
    </head>
    <body>

        <div class="chat-container">
            <!-- Sidebar -->
            <div class="sidebar">
                <h3>Shops You've Chatted With</h3>
                <ul>
                    <%
                        if (chattedOwners != null && !chattedOwners.isEmpty()) {
                            for (Users u : chattedOwners) {
                    %>
                    <li>
                        <a href="chatWithShop?receiverID=<%= u.getUserID()%>">
                            ID: <%= u.getUserID()%> - <%= u.getUsername()%>
                        </a>
                    </li>
                    <%
                        }
                    } else {
                    %>
                    <li>No shop chats yet.</li>
                        <%
                            }
                        %>
                </ul>
            </div>

            <!-- Chat area -->
            <div class="chat-box">
                <% if (receiverID != null) {%>
                <div class="chat-header">Chat with Shop ID: <%= receiverID%></div>

                <div class="messages">
                    <%
                        if (messages != null && !messages.isEmpty()) {
                            for (Messages m : messages) {
                                boolean isSelf = m.getSenderID().getUserID().equals(currentUser.getUserID());
                    %>
                    <div class="message <%= isSelf ? "self" : "other"%>">
                        <strong><%= isSelf ? "You" : m.getSenderID().getUsername()%>:</strong>
                        <br><%= m.getContent()%>
                        <small><%= m.getTimestamp()%></small>
                    </div>
                    <%
                        }
                    } else {
                    %>
                    <p>No messages yet.</p>
                    <%
                        }
                    %>
                </div>

                <form class="chat-form" action="chatWithShop" method="post">
                    <input type="hidden" name="receiverID" value="<%= receiverID%>">
                    <input type="text" name="message" placeholder="Type your message..." required>
                    <button type="submit">Send</button>
                </form>
                <% } else { %>
                <p>Select a store to start chatting.</p>
                <% }%>

                <div class="back-link">
                    <a href="<%= request.getContextPath()%>/home">← Back to Home</a>
                </div>
            </div>
        </div>

    </body>
</html>

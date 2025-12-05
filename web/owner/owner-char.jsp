<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Messages, model.Users" %>

<%
    Users currentUser = (Users) session.getAttribute("UserLogin");
    List<Users> chattingUsers = (List<Users>) request.getAttribute("chattingUsers");
    List<Messages> messages = (List<Messages>) request.getAttribute("messages");
    Integer receiverID = (Integer) request.getAttribute("receiverID");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Chat với Khách</title>
        <style>
            body {
                margin: 0;
                font-family: 'Segoe UI', sans-serif;
                background-color: #f0f2f5;
            }

            .chat-container {
                display: flex;
                height: 100vh;
            }

            .user-list {
                width: 280px;
                background-color: #fff;
                border-right: 1px solid #ddd;
                padding: 20px;
                box-shadow: 2px 0 5px rgba(0,0,0,0.05);
                overflow-y: auto;
            }

            .user-list h3 {
                margin-top: 0;
                font-size: 18px;
                border-bottom: 1px solid #eee;
                padding-bottom: 10px;
            }

            .user-list ul {
                list-style: none;
                padding: 0;
            }

            .user-list li {
                margin: 10px 0;
            }

            .user-list a {
                text-decoration: none;
                color: #007bff;
                display: block;
                padding: 8px 12px;
                border-radius: 8px;
                transition: background-color 0.2s ease;
            }

            .user-list a:hover {
                background-color: #e9f5ff;
            }

            .chat-box {
                flex: 1;
                padding: 20px;
                display: flex;
                flex-direction: column;
                background-color: #f9fbfc;
            }

            .chat-box h3 {
                margin-top: 0;
                margin-bottom: 15px;
                color: #333;
                border-bottom: 1px solid #ccc;
                padding-bottom: 10px;
            }

            .messages {
                flex: 1;
                overflow-y: auto;
                display: flex;
                flex-direction: column;
                gap: 12px;
                padding-right: 10px;
            }

            .message {
                padding: 10px 15px;
                border-radius: 16px;
                max-width: 60%;
                word-wrap: break-word;
                box-shadow: 0 2px 5px rgba(0, 0, 0, 0.07);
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
                color: #777;
            }

            .chat-form {
                display: flex;
                margin-top: 15px;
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
            }

            .chat-form button:hover {
                background-color: #218838;
            }

            .no-message {
                color: #777;
            }
        </style>
    </head>
    <body>
        <div style="padding: 15px 20px;">
            <a href="<%= request.getContextPath()%>/owners" style="text-decoration: none; color: #007bff; font-weight: 600;">
                ← Home
            </a>
        </div>
        <div class="chat-container">
            <!-- Left: user list -->
            <div class="user-list">
                <h3>Danh sách khách đã nhắn</h3>
                <ul>
                    <% if (chattingUsers != null && !chattingUsers.isEmpty()) {
                            for (Users u : chattingUsers) {%>
                    <li>
                        <a href="chatWithShop?receiverID=<%= u.getUserID()%>">
                            ID: <%= u.getUserID()%> - <%= u.getUsername()%>
                        </a>
                    </li>
                    <% }
                    } else { %>
                    <li>Chưa có khách nào nhắn tin.</li>
                        <% } %>
                </ul>
            </div>

            <!-- Right: chat box -->
            <div class="chat-box">
                <% if (receiverID != null) {%>
                <h3>Đang chat với User ID: <%= receiverID%></h3>

                <div class="messages">
                    <% if (messages != null && !messages.isEmpty()) {
                            for (Messages m : messages) {
                                boolean isSelf = m.getSenderID().getUserID().equals(currentUser.getUserID());
                    %>
                    <div class="message <%= isSelf ? "self" : "other"%>">
                        <strong><%= isSelf ? "Bạn" : m.getSenderID().getUsername()%>:</strong><br>
                        <%= m.getContent()%>
                        <small><%= m.getTimestamp()%></small>
                    </div>
                    <% }
                    } else { %>
                    <p class="no-message">Chưa có tin nhắn nào.</p>
                    <% }%>
                </div>

                <form class="chat-form" action="chatWithShop" method="post">
                    <input type="hidden" name="receiverID" value="<%= receiverID%>">
                    <input type="text" name="message" placeholder="Gõ tin nhắn..." required>
                    <button type="submit">Gửi</button>
                </form>
                <% } else { %>
                <p>Chọn người dùng để bắt đầu chat.</p>
                <% }%>
            </div>
        </div>

    </body>
</html>

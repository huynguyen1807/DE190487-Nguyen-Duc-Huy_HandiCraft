<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Messages" %>
<%@ page import="model.Users" %>
<%
    List<Messages> messages = (List<Messages>) request.getAttribute("messages");
    Integer receiverID = (Integer) request.getAttribute("receiverID");
    Users currentUser = (Users) session.getAttribute("UserLogin");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Chat</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>
            .chat-box {
                max-width: 700px;
                margin: 40px auto;
                border: 1px solid #ddd;
                padding: 20px;
                border-radius: 12px;
                background-color: #f9f9f9;
            }
            .message {
                margin: 10px 0;
                padding: 10px 15px;
                border-radius: 20px;
                max-width: 75%;
                word-wrap: break-word;
            }
            .message.self {
                background-color: #d1e7dd;
                text-align: right;
            }
            .message.other {
                background-color: #e2e3e5;
                text-align: left;
            }
        </style>
    </head>
    <body>
        <%
            String role = currentUser.getRoleID().getRoleName();
            String redirectLink = "Store Owner".equals(role) ? "owner.jsp" : "home";
        %>
        <%
            if (!"Store Owner".equals(role)) {
        %>
        <%@ include file="../header.jsp" %>
        <%
            }
        %>
        <div class="chat-box">
            <h4 class="text-center mb-4">Chat with User ID: <%= receiverID%></h4>

            <div class="mb-4">
                <% if (messages != null && !messages.isEmpty()) {
                        for (Messages m : messages) {
                            boolean isSelf = m.getSenderID().getUserID().equals(currentUser.getUserID());
                %>
                <div class="d-flex <%= isSelf ? "justify-content-end" : "justify-content-start"%> mb-2">
                    <div class="message <%= isSelf ? "self" : "other"%>">
                        <small><strong><%= isSelf ? "You" : "User " + m.getSenderID().getUserID()%>:</strong></small><br>
                        <%= m.getContent()%><br>
                        <small class="text-muted"><%= m.getTimestamp()%></small>
                    </div>
                </div>
                <% }
                } else { %>
                <p class="text-center text-muted">No messages yet.</p>
                <% }%>
            </div>

            <form action="${pageContext.request.contextPath}/chatWithShop" method="post" class="d-flex gap-2">
                <input type="hidden" name="receiverID" value="<%= receiverID%>">
                <input type="text" name="message" class="form-control" placeholder="Type your message..." required>
                <button type="submit" class="btn btn-success">Send</button>
            </form>


            <div class="mt-4 text-center">
                <a href="<%= request.getContextPath() + "/" + redirectLink%>" class="text-decoration-none">
                    ← Back to <%= "Store Owner".equals(role) ? "Shop Home" : "Home"%>
                </a>
            </div>
        </div>

    </body>
</html>

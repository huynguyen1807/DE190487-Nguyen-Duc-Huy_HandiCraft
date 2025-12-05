package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import model.Messages;
import model.Users;
import service.ChatService;

@WebServlet("/chatWithShop")
public class ChatServlet extends HttpServlet {

    private ChatService chatService;

    @Override
    public void init() {
        chatService = new ChatService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Users currentUser = (Users) session.getAttribute("UserLogin");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String receiverIdParam = request.getParameter("receiverID");
        Integer receiverID = null;
        if (receiverIdParam != null) {
            receiverID = Integer.parseInt(receiverIdParam);
            List<Messages> messages = chatService.getChatBetween(currentUser.getUserID(), receiverID);
            request.setAttribute("messages", messages);
            request.setAttribute("receiverID", receiverID);
        }

        // Check if current user is a store owner or a regular user
        String role = currentUser.getRoleID().getRoleName();

        if ("Store Owner".equalsIgnoreCase(role)) {
            // Store owner: load users who messaged the store
            List<Users> chattingUsers = chatService.getUsersChattedWith(currentUser.getUserID());
            request.setAttribute("chattingUsers", chattingUsers);
            request.getRequestDispatcher("/owner/owner-char.jsp").forward(request, response);
        } else {
            // Regular user: load stores that user has chatted with
            List<Users> chattedOwners = chatService.getShopsChattedWith(currentUser.getUserID());
            request.setAttribute("chattedOwners", chattedOwners);
            request.getRequestDispatcher("/user/userChat.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Users sender = (Users) session.getAttribute("UserLogin");

        if (sender == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String messageContent = request.getParameter("message");
        int receiverID = Integer.parseInt(request.getParameter("receiverID"));

        if (messageContent == null || messageContent.trim().isEmpty()) {
            response.sendRedirect("chatWithShop?receiverID=" + receiverID);
            return;
        }

        Users receiver = new Users();
        receiver.setUserID(receiverID);

        Messages msg = new Messages();
        msg.setContent(messageContent);
        msg.setSenderID(sender);
        msg.setReceiverID(receiver);
        msg.setTimestamp(new Date());

        chatService.sendMessage(msg);

        response.sendRedirect("chatWithShop?receiverID=" + receiverID);
    }
}

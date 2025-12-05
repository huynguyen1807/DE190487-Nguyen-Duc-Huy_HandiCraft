/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.Users;
import service.ChatService;

/**
 *
 * @author doanc
 */
@WebServlet(name = "OwnerChatServlet", urlPatterns = {"/OwnerChatServlet"})
public class OwnerChatServlet extends HttpServlet {

    private ChatService chatService;

    @Override
    public void init() {
        chatService = new ChatService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Users owner = (Users) session.getAttribute("UserLogin");

        if (owner == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<Users> chattingUsers = chatService.getChatSendersForOwner(owner.getUserID());
        request.setAttribute("chattingUsers", chattingUsers);
        request.getRequestDispatcher("/owner/owner-char.jsp").forward(request, response);
    }
}

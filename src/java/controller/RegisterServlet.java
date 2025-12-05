/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import model.Roles;
import model.Users;
import service.UserService;

/**
 *
 * @author HUNG
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/RegisterServlet"})
public class RegisterServlet extends HttpServlet {
private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Lấy dữ liệu từ form
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String idNumber = request.getParameter("idNumber");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");
            String roleIdStr = request.getParameter("roleID");

            // Tạo đối tượng Users
            Users user = new Users();
            user.setUsername(username);
            user.setPassword(password);
            user.setIDNumber(idNumber);
            user.setEmail(email);
            user.setPhone(phone);
            user.setAddress(address);
            user.setStatus(true);
            user.setCreateTime(new Date());

            // Tạo đối tượng Role
            int roleId = Integer.parseInt(roleIdStr);
            Roles role = new Roles();
            role.setRoleID(roleId);
            user.setRoleID(role);

            // Tạo UserCode đơn giản (ví dụ: USER123)
            String userCode = userService.generateNextUserCode();
            user.setUserCode(userCode);

            // Gọi service để lưu vào DB
            userService.insertUser(user);

            // Đăng ký xong chuyển về trang đăng nhập
            response.sendRedirect("login.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Lỗi khi đăng ký: " + e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}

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
import model.Course;
import service.CourseService;

/**
 *
 * @author ADMIN
 */
@WebServlet(name = "SearchServlet", urlPatterns = {"/search-course"})
public class SearchServlet extends HttpServlet {

    private CourseService courseService = new CourseService();
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String query = request.getParameter("query");
        try {
            Course learningSession = courseService.createLearningSession(query);
            // Lưu phiên học tạm thời vào HttpSession
            request.getSession().setAttribute("learningSession", learningSession);
            response.sendRedirect(request.getContextPath() + "/learning");
        } catch (Exception e) {
            // Xử lý lỗi
        }
    }
}

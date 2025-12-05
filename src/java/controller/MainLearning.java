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

/**
 *
 * @author ADMIN
 */
@WebServlet(name = "MainLearning", urlPatterns = {"/MainLearning"})
public class MainLearning extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Logic lấy danh sách khóa học đã lưu từ DB (nếu có)
        // List<Course> savedCourses = courseService.getSavedCourses(userId);
        // request.setAttribute("savedCourses", savedCourses);
        request.getRequestDispatcher("main_learning.jsp").forward(request, response);
    }

}

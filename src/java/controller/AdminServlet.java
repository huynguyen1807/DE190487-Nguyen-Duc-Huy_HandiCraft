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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import service.OrderService;
import service.ProductService;
import service.UserService;
import listener.ActiveUserListener;
import model.Orders;
import model.Users;

/**
 *
 * @author doanc
 */
@WebServlet(name = "AdminServlet", urlPatterns = {"/AdminServlet"})
public class AdminServlet extends HttpServlet {

    private UserService userService = new UserService();
    private OrderService orderService = new OrderService();
    private ProductService proService = new ProductService();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet AdminServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AdminServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("topBuyers".equals(action)) {
            int userId = request.getParameter("userId") != null ? Integer.parseInt(request.getParameter("userId")) : -1;
            int page = request.getParameter("page") != null ? Integer.parseInt(request.getParameter("page")) : 1;
            List<Object[]> result = userService.getTop5Buyers();
            List<Users> topUsers = new ArrayList<>();

            for (Object[] row : result) {
                Users user = (Users) row[0];  // o.user
                topUsers.add(user);
            }
            List<Orders> orders = userId != -1 ? orderService.getOrdersByUserID(userId) : null;

            // Pagination logic
            int pageSize = 10;
            int totalOrders = orders != null ? orders.size() : 0;
            int totalPages = (int) Math.ceil(totalOrders / (double) pageSize);
            int fromIndex = (page - 1) * pageSize;
            int toIndex = Math.min(fromIndex + pageSize, totalOrders);
            List<Orders> pagedOrders = orders != null ? orders.subList(fromIndex, toIndex) : null;

            request.setAttribute("topBuyers", topUsers);
            request.setAttribute("orders", pagedOrders);
            request.setAttribute("selectedUserId", userId);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);

            request.getRequestDispatcher("admin/top-buyers.jsp").forward(request, response);
        }

        int totalUsers = userService.countUsers();
        int totalOrders = orderService.countOrders();
        double totalRevenue = orderService.calculateTotalRevenue();
        int totalProducts = proService.getAllProducts().size();
        int activeUsers = ActiveUserListener.getActiveSessions();

        request.setAttribute("activeUsers", activeUsers);
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("totalOrders", totalOrders);
        request.setAttribute("totalRevenue", totalRevenue);
        request.setAttribute("totalProducts", totalProducts);

        request.getRequestDispatcher("admin.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("viewBestSellers".equalsIgnoreCase(action)) {
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);

            ProductService proService = new ProductService(); // or inject it
            Map<Integer, BigDecimal> monthlySales = proService.getMonthlySales(currentYear);
            List<Object[]> bestSellingProducts = proService.getTop5BestSellers();

            request.setAttribute("monthlySales", monthlySales);
            request.setAttribute("bestSellingProducts", bestSellingProducts);
            request.setAttribute("year", currentYear);

            request.getRequestDispatcher("admin/salesChart.jsp").forward(request, response);
            return;
        }

        // ... other actions
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

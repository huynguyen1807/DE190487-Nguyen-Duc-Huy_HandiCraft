/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import model.OrderDetails;
import model.ProductDetail;
import model.Users;
import service.OrderDetailService;
import service.ProductDetailService;

/**
 *
 * @author doanc
 */
public class OwnerOrderServlet extends HttpServlet {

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
            out.println("<title>Servlet OwnerOrderServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OwnerOrderServlet at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession();
        Users currentOwner = (Users) session.getAttribute("UserLogin");

        if (currentOwner == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        OrderDetailService orderDetailService = new OrderDetailService();
        List<OrderDetails> allOrderDetails = orderDetailService.findOrderDetailsByOwnerUserCode(currentOwner);

        // Pagination logic
        int recordsPerPage = 10;
        int totalRecords = allOrderDetails.size();

        // Get current page from request (default to 1)
        int currentPage = 1;
        String pageParam = request.getParameter("page");
        if (pageParam != null) {
            try {
                currentPage = Integer.parseInt(pageParam);
            } catch (NumberFormatException e) {
                currentPage = 1;
            }
        }

// Total records and pages
        int totalPages = (int) Math.ceil((double) totalRecords / recordsPerPage);

// Ensure currentPage is within bounds
        if (totalPages == 0) {
            currentPage = 1;
        } else {
            if (currentPage < 1) {
                currentPage = 1;
            }
            if (currentPage > totalPages) {
                currentPage = totalPages;
            }
        }

// Calculate start and end safely
        int start = Math.max((currentPage - 1) * recordsPerPage, 0);
        int end = Math.min(start + recordsPerPage, totalRecords);

// Protect against sublist on empty list
        List<OrderDetails> pagedOrderDetails = totalRecords == 0 ? new ArrayList<>()
                : allOrderDetails.subList(start, end);

        // Set attributes for JSP
        request.setAttribute("ownerOrderDetails", pagedOrderDetails);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);

        request.getRequestDispatcher("owner/ownerOrder.jsp").forward(request, response);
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
        int orderDetailID = Integer.parseInt(request.getParameter("orderDetailID"));

        OrderDetailService orderDetailService = new OrderDetailService();
        ProductDetailService productDetailService = new ProductDetailService();

        try {
            OrderDetails od = orderDetailService.find(orderDetailID);
            ProductDetail pd = od.getProductDetailID();

            if ("confirm".equalsIgnoreCase(action)) {
                int quantity = od.getQuantity();
                int stock = pd.getStock();

                if (stock < quantity) {
                    throw new IllegalArgumentException("Not enough stock to confirm the order.");
                }

                // Update stock and order status
                pd.setStock(stock - quantity);
                productDetailService.update(pd);

                od.setDeliveryStatus("Shipping");
                od.setIsConfirmed(true);
                orderDetailService.update(od);

                request.setAttribute("message", "Order confirmed and stock updated.");
            } else if ("cancel".equalsIgnoreCase(action)) {
                String reason = request.getParameter("cancelReason");

                if (reason == null || reason.trim().isEmpty()) {
                    throw new IllegalArgumentException("Cancellation reason is required.");
                }

                od.setDeliveryStatus("Cancelled");
                od.setIsConfirmed(false);
                orderDetailService.update(od);

                // Optional: log or save the reason somewhere
                System.out.println("OrderDetail #" + orderDetailID + " cancelled. Reason: " + reason);

                request.setAttribute("message", "Order cancelled with reason: " + reason);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
        }
        Users currentOwner = (Users) request.getSession().getAttribute("UserLogin");

        List<OrderDetails> ownerOrderDetails = orderDetailService.findOrderDetailsByOwnerUserCode(currentOwner);

        request.setAttribute("ownerOrderDetails", ownerOrderDetails);
        request.getRequestDispatcher("owner/ownerOrder.jsp").forward(request, response);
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

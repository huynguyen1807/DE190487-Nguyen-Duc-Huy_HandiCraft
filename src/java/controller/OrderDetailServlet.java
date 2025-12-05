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
public class OrderDetailServlet extends HttpServlet {

    private OrderDetailService orderDetailService;

    @Override
    public void init() throws ServletException {
        this.orderDetailService = new OrderDetailService();
    }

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
            out.println("<title>Servlet OrderDetailServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderDetailServlet at " + request.getContextPath() + "</h1>");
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
        Users currentUser = (Users) session.getAttribute("UserLogin");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");
        String orderIdParam = request.getParameter("orderID");

        if ("viewDetail".equalsIgnoreCase(action) && orderIdParam != null) {
            try {
                int orderId = Integer.parseInt(orderIdParam);

                // Optional: Validate if the order belongs to this user
                List<OrderDetails> orderDetailList = orderDetailService.getOrderDetailsByOrderId(orderId);

                request.setAttribute("orderDetails", orderDetailList);
                request.getRequestDispatcher("user/orderDetail.jsp").forward(request, response);
                return;

            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid order ID");
                return;
            }
        }

        // Default: show all orders of the user
        List<OrderDetails> orderDetailList = orderDetailService.getOrderDetailsByUser(currentUser);
        request.setAttribute("orderDetails", orderDetailList);
        request.getRequestDispatcher("user/orderDetail.jsp").forward(request, response);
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

        if ("cancelOrder".equalsIgnoreCase(action)) {
            try {
                int orderDetailID = Integer.parseInt(request.getParameter("orderDetailID"));
                String reason = request.getParameter("reason");

                OrderDetailService orderDetailService = new OrderDetailService();
                OrderDetails od = orderDetailService.find(orderDetailID);

                if (od == null) {
                    request.setAttribute("error", "Order not found.");
                    request.getRequestDispatcher("user/orderDetail.jsp").forward(request, response);
                    return;
                }

                String status = od.getDeliveryStatus();

                if ("Pending".equalsIgnoreCase(status) || "Shipping".equalsIgnoreCase(status)) {
                    ProductDetailService productDetailService = new ProductDetailService();
                    ProductDetail productDetail = od.getProductDetailID();

                    if ("Shipping".equalsIgnoreCase(status)) {
                        int currentStock = productDetail.getStock();
                        productDetail.setStock(currentStock + od.getQuantity());
                        productDetailService.update(productDetail);
                    }

                    od.setDeliveryStatus("Cancelled");
                    od.setCancelReason(reason);
                    orderDetailService.update(od);

                    request.setAttribute("message", "Order cancelled successfully.");
                } else {
                    request.setAttribute("error", "This order cannot be cancelled.");
                }

            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "An error occurred while cancelling the order.");
            }

            response.sendRedirect("OrderDetailServlet");
            return;

        } else if ("userConfirmReceived".equalsIgnoreCase(action)) {
            OrderDetails od = null; // ✅ Declare outside try
            try {
                int orderDetailID = Integer.parseInt(request.getParameter("orderDetailID"));
                OrderDetailService orderDetailService = new OrderDetailService();
                od = orderDetailService.find(orderDetailID); // assign inside try

                if (od == null) {
                    request.setAttribute("error", "Order not found.");
                    request.getRequestDispatcher("user/orderDetail.jsp").forward(request, response);
                    return;
                }

                if ("Shipping".equalsIgnoreCase(od.getDeliveryStatus())) {
                    od.setDeliveryStatus("Delivered");
                    orderDetailService.update(od);
                    request.setAttribute("message", "Order confirmed as received.");
                } else {
                    request.setAttribute("error", "Order cannot be confirmed. Current status: " + od.getDeliveryStatus());
                }

            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "An error occurred while confirming the order.");
            }

            if (od != null) {
                response.sendRedirect("OrderDetailServlet?action=viewDetail&orderID=" + od.getOrderID().getOrderID());
            } else {
                response.sendRedirect("OrderDetailServlet");
            }

            return;
        }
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

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.vnpay.common;

import dao.OrderDao;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.OrderDetails;
import model.Orders;
import model.Payments;
import model.ShoppingCart;
import model.Users;
import service.CartService;
import service.OrderDetailService;
import service.PaymentService;
import service.UserService;

/**
 *
 * @author HP
 */
public class VnpayReturn extends HttpServlet {

    OrderDao orderDao = new OrderDao();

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
        HttpSession session = request.getSession();
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            Map<String, String> fields = new HashMap<>();
            for (Enumeration<String> params = request.getParameterNames(); params.hasMoreElements();) {
                String fieldName = URLEncoder.encode(params.nextElement(), StandardCharsets.US_ASCII.toString());
                String fieldValue = URLEncoder.encode(request.getParameter(fieldName), StandardCharsets.US_ASCII.toString());
                if (fieldValue != null && !fieldValue.isEmpty()) {
                    fields.put(fieldName, fieldValue);
                }
            }

            String vnp_SecureHash = request.getParameter("vnp_SecureHash");
            fields.remove("vnp_SecureHashType");
            fields.remove("vnp_SecureHash");

            String signValue = Config.hashAllFields(fields);
            if (signValue.equals(vnp_SecureHash)) {
                String txnStatus = request.getParameter("vnp_TransactionStatus");
                String orderIdStr = request.getParameter("vnp_TxnRef");
                int orderIdInt = Integer.parseInt(orderIdStr);

                Orders order = orderDao.getOrderById(orderIdInt);
                boolean transSuccess = false;

                Payments payment = new Payments();

                if ("00".equals(txnStatus)) {
                    // Transaction SUCCESS
                    order.setPaymentStatus("Completed");
                    order.setOrderDate(new Date());
                    transSuccess = true;

                    BigDecimal amount = order.getTotalAmount().divide(BigDecimal.valueOf(100));
                    payment.setOrderID(order);
                    payment.setAmount(amount);
                    payment.setPaymentMethod("VNPay");
                    payment.setTransactionDate(new Date());

                    Users user = (Users) session.getAttribute("UserLogin");

                    CartService cartDao = new CartService();
                    List<ShoppingCart> cartItems = cartDao.getCartItemsByUser(user);

                    OrderDetailService orderDetailService = new OrderDetailService();
                    for (ShoppingCart item : cartItems) {
                        OrderDetails detail = new OrderDetails();
                        detail.setOrderID(order);
                        detail.setProductID(item.getProductID());
                        detail.setQuantity(item.getQuantity());
                        detail.setPrice(item.getProductDetailID().getPrice());
                        detail.setDeliveryStatus("Pending");
                        detail.setIsConfirmed(false);
                        detail.setProductDetailID(item.getProductDetailID());
                        orderDetailService.insert(detail);
                    }

                    BigDecimal currentSpent = user.getUserTotalSpent();
                    if (currentSpent == null) {
                        currentSpent = BigDecimal.ZERO;
                    }
                    BigDecimal newSpent = currentSpent.add(amount);
                    user.setUserTotalSpent(newSpent);

                    UserService userService = new UserService();
                    userService.updateRank(user);

                    cartDao.deleteCartByUser(user);
                    session.removeAttribute("cart");

                    // ✅ Only create payment on successful transaction
                    PaymentService paymentService = new PaymentService();
                    paymentService.createPayment(payment);
                } else {
                    // Transaction FAILED
                    order.setPaymentStatus("Failed");
                    log("Transaction failed with status: " + txnStatus);
                }

                // Set shipping address (in both cases)
                String street = (String) session.getAttribute("streetAddress");
                String zip = (String) session.getAttribute("zipCode");
                String phone = (String) session.getAttribute("phone");
                String firstName = (String) session.getAttribute("firstName");
                String lastName = (String) session.getAttribute("lastName");

                if (street != null && phone != null && firstName != null && lastName != null) {
                    String shippingAddress = firstName + " " + lastName + ", " + street + ", ZIP: " + zip + ", Phone: " + phone;
                    order.setShippingAddress(shippingAddress);
                }

                orderDao.updateOrder(order); // update in both success/failure cases

                request.setAttribute("transResult", transSuccess);
                request.getRequestDispatcher("paymentResult.jsp").forward(request, response);
            } else {
                log("Invalid signature - transaction rejected.");
                response.sendRedirect("paymentError.jsp");
            }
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
        processRequest(request, response);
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
        processRequest(request, response);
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

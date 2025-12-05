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
import java.math.BigDecimal;
import java.util.Date;
import model.OrderDetails;
import model.Payments;
import model.Users;
import service.OrderDetailService;
import service.PaymentService;
import service.UserService;

/**
 *
 * @author doanc
 */
@WebServlet(name = "AdminPaymentServlet", urlPatterns = {"/AdminPaymentServlet"})
public class AdminPaymentServlet extends HttpServlet {

    private final OrderDetailService orderDetailService = new OrderDetailService();
    private final PaymentService paymentService = new PaymentService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        int orderDetailID = Integer.parseInt(request.getParameter("orderDetailID"));
        BigDecimal amount = new BigDecimal(request.getParameter("amount"));

        OrderDetails od = orderDetailService.find(orderDetailID);
        if (od == null) {
            request.setAttribute("error", "Order not found.");
            request.getRequestDispatcher("admin/orderManagement.jsp").forward(request, response);
            return;
        }

        if ("refund".equalsIgnoreCase(action)) {
            Payments existingPayment = paymentService.getPaymentsByOrderID(od.getOrderID().getOrderID());
            if (existingPayment != null) {
                existingPayment.setPaymentMethod("Refund");
                existingPayment.setAmount(amount); // refund = negative
                existingPayment.setTransactionDate(new Date());
                paymentService.update(existingPayment);
            } else {
                Payments refund = new Payments();
                refund.setOrderID(od.getOrderID());
                refund.setPaymentMethod("Refund");
                refund.setAmount(amount);
                refund.setTransactionDate(new Date());
                paymentService.createPayment(refund);
            }

            // Update customer spent
            Users user = od.getOrderID().getUserID();
            BigDecimal currentSpent = user.getUserTotalSpent() == null ? BigDecimal.ZERO : user.getUserTotalSpent();
            BigDecimal newSpent = currentSpent.subtract(amount);
            if (newSpent.compareTo(BigDecimal.ZERO) < 0) {
                newSpent = BigDecimal.ZERO;
            }
            user.setUserTotalSpent(newSpent);

            UserService userService = new UserService();
            userService.update(user);

            // Update order detail
            od.setPaided(true);
            orderDetailService.update(od);

            request.setAttribute("message", "Refund issued successfully.");

        } else if ("payShop".equalsIgnoreCase(action)) {
            Payments existingPayment = paymentService.getPaymentsByOrderID(od.getOrderID().getOrderID());
            if (existingPayment != null) {
                existingPayment.setPaymentMethod("Pay Shop");
                existingPayment.setAmount(amount);
                existingPayment.setTransactionDate(new Date());
                paymentService.update(existingPayment);
            } else {
                Payments shopPayment = new Payments();
                shopPayment.setOrderID(od.getOrderID());
                shopPayment.setPaymentMethod("Pay Shop");
                shopPayment.setAmount(amount);
                shopPayment.setTransactionDate(new Date());
                paymentService.createPayment(shopPayment);
            }

            // Update shop owner profit
            Users shopOwner = od.getProductID().getUserCode(); // Assuming this is owner
            BigDecimal currentProfit = shopOwner.getUserTotalSpent() == null ? BigDecimal.ZERO : shopOwner.getUserTotalSpent();
            BigDecimal newProfit = currentProfit.add(amount);
            shopOwner.setUserTotalSpent(newProfit);

            UserService userService = new UserService();
            userService.update(shopOwner);

            // Update order detail
            od.setPaided(true);
            orderDetailService.update(od);

            request.setAttribute("message", "Shop payment completed.");
        }

// Redirect to admin order management
        response.sendRedirect("OrderManagement");
    }
}

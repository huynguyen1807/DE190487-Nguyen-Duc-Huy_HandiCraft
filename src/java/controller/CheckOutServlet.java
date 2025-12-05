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
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.List;
import model.Rank;
import model.ShoppingCart;
import model.Users;
import service.UserService;

/**
 *
 * @author doanc
 */
@WebServlet("/Checkout")
public class CheckOutServlet extends HttpServlet {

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
            out.println("<title>Servlet CheckOutServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CheckOutServlet at " + request.getContextPath() + "</h1>");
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

        Users user = (Users) session.getAttribute("UserLogin");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 2. Get cart items from session with null check
        List<ShoppingCart> cartItems = (List<ShoppingCart>) session.getAttribute("cartItems");

        // Debug logging
        log("User: " + (user != null ? user.getEmail() : "null"));
        log("Cart Items: " + (cartItems != null ? cartItems.size() : "null"));

        // 3. Check if cart is empty
        if (cartItems == null || cartItems.isEmpty()) {
            session.setAttribute("error", "Your cart is empty");
            response.sendRedirect("CartServlet");
            return;
        }

        // 4. Calculate total
//        System.out.println("userRank = " + userRank);
//        System.out.println("List size = " + userRank.getRankDiscountList().size());
//        System.out.println("Discount: " + discountPercentage);
        // 5. Set attributes for JSP
        request.setAttribute("user", user);
//        request.setAttribute("total", total);

        // 6. Forward to checkout page
        request.getRequestDispatcher("user/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        Users user = (Users) session.getAttribute("UserLogin");
        // 1. Get form data
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String company = request.getParameter("company");
        String streetAddress = request.getParameter("streetAddress");
        String zipCode = request.getParameter("zipCode");
        String phone = request.getParameter("phone");

        // 2. Store shipping info in session (optional, or pass via request)
        session.setAttribute("email", email);
        session.setAttribute("firstName", firstName);
        session.setAttribute("lastName", lastName);
        session.setAttribute("company", company);
        session.setAttribute("streetAddress", streetAddress);
        session.setAttribute("zipCode", zipCode);
        session.setAttribute("phone", phone);

        List<ShoppingCart> cartItems = (List<ShoppingCart>) session.getAttribute("cartItems");

        BigDecimal total = cartItems.stream()
                .map(item -> item.getProductDetailID().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Rank userRank = user.getRankID(); // Assuming getRankID() returns a Rank object
        UserService userService = new UserService();
        BigDecimal discountPercentage = BigDecimal.ZERO; // Default to 0%

        if (userRank != null && userRank.getRankDiscountList() != null && !userRank.getRankDiscountList().isEmpty()) {
            discountPercentage = userService.findPercentageByRankID(userRank);
        }
        request.setAttribute("discountPercentage", discountPercentage);
        request.setAttribute("cartItems", cartItems);
        // 3. (Optional) Validate fields here
        // 4. Redirect to payment.jsp
        request.getRequestDispatcher("user/payment.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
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

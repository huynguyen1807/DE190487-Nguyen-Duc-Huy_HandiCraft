/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.ShoppingCartDao;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import model.ProductDetail;
import model.Products;
import model.ShoppingCart;
import model.Users;
import service.CartService;
import service.ProductDetailService;
import service.ProductService;

/**
 *
 * @author doanc
 */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {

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
            out.println("<title>Servlet CartServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CartServlet at " + request.getContextPath() + "</h1>");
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
        System.out.println("Received parameters:");
        for (Enumeration<String> params = request.getParameterNames(); params.hasMoreElements();) {
            String paramName = params.nextElement();
            System.out.println(paramName + " = " + request.getParameter(paramName));
        }
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("UserLogin");

        if (user == null) {
            response.sendRedirect("home.jsp");
            return;
        }

        try {
            ShoppingCartDao cartDao = new ShoppingCartDao();
            List<ShoppingCart> cartItems = cartDao.findByUser(user);
            request.setAttribute("cartItems", cartItems);

            // Calculate total
            double total = 69.0;
            request.setAttribute("total", total);

            request.getRequestDispatcher("/user/userCart.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error loading cart: " + e.getMessage());
            request.getRequestDispatcher("/user/userCart.jsp").forward(request, response);
        }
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
        System.out.println("Received parameters:");
        for (Enumeration<String> params = request.getParameterNames(); params.hasMoreElements();) {
            String paramName = params.nextElement();
            System.out.println(paramName + " = " + request.getParameter(paramName));
        }

        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        try {
            // 1. Get current user
            Users user = (Users) session.getAttribute("UserLogin");
            if (user == null) {
                session.setAttribute("error", "Please login first");
                response.sendRedirect("login.jsp");
                return;
            }
            CartService cartService = new CartService();

            if ("update".equals(action)) {
                String cartIdParam = request.getParameter("cartId");
                String quantityParam = request.getParameter("quantity");

                // 3. Validate parameters
                if (cartIdParam == null || quantityParam == null) {
                    throw new IllegalArgumentException("Missing required parameters");
                }

                int cartId = Integer.parseInt(cartIdParam);
                int newQuantity = Integer.parseInt(quantityParam);

                // 4. Verify ownership and get cart item
                ShoppingCart cartItem = cartService.getProductById(cartId);
                if (cartItem == null || !cartItem.getUserID().getUserID().equals(user.getUserID())) {
                    throw new SecurityException("Cart item not found or doesn't belong to user");
                }

                // 5. Check stock availability
                int availableStock = cartItem.getProductDetailID().getStock();
                if (newQuantity > availableStock) {
                    throw new IllegalArgumentException("Quantity exceeds available stock. Max: " + availableStock);
                }

                // 6. Validate minimum quantity
                if (newQuantity < 1) {
                    newQuantity = 1; // Enforce minimum
                }

                // 7. Update quantity
                cartItem.setQuantity(newQuantity);
                cartService.updateCart(cartItem);
                session.setAttribute("message", "Quantity updated successfully");
            }

            if ("remove".equals(action)) {
                String cartIdParam = request.getParameter("cartId");
                if (cartIdParam == null || cartIdParam.isEmpty()) {
                    throw new IllegalArgumentException("Missing cart ID");
                }

                int cartId = Integer.parseInt(cartIdParam);

                // 3. Verify the cart item belongs to current user
                ShoppingCart cartItem = cartService.getProductById(cartId);
                if (cartItem == null || !cartItem.getUserID().getUserID().equals(user.getUserID())) {
                    throw new SecurityException("Cart item not found or doesn't belong to user");
                }

                // 4. Perform removal
                cartService.deleteCart(cartId);
                session.setAttribute("message", "Item removed successfully");
            }
            // 2. Parse parameters
            int productId = Integer.parseInt(request.getParameter("productId"));
            int detailId = Integer.parseInt(request.getParameter("detailId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            // 3. Get product and product detail
            ProductDetailService proDetailService = new ProductDetailService();
            ProductDetail proDetail = proDetailService.getProductById(detailId);

            ProductService proService = new ProductService();
            Products product = proService.findByIdWithDetails(productId);

            // 4. Check stock availability
            int availableStock = proDetail.getStock();
            if (availableStock < quantity) {
                session.setAttribute("error", "Quantity exceeds available stock! Available: " + availableStock);
                response.sendRedirect("productDetail.jsp?id=" + productId);
                return;
            }

            // 5. Check for existing cart item
            ShoppingCart existingItem = cartService.findExistingCartItem(user, product, proDetail);

            if (existingItem != null) {
                // 6. Calculate new total quantity and validate stock
                int newQuantity = existingItem.getQuantity() + quantity;
                if (newQuantity > availableStock) {
                    session.setAttribute("error",
                            "Cannot add " + quantity + " more. You already have "
                            + existingItem.getQuantity() + " in cart. Available stock: " + availableStock);
                    response.sendRedirect("ProductDetailServlet?id=" + productId);
                    return;
                }

                // 7. Update existing item
                existingItem.setQuantity(newQuantity);
                cartService.updateCart(existingItem);
                session.setAttribute("message", "Quantity updated in your cart!");
            } else {
                // 8. Create new cart item
                ShoppingCart newItem = new ShoppingCart();
                newItem.setQuantity(quantity);
                newItem.setProductDetailID(proDetail);
                newItem.setProductID(product);
                newItem.setUserID(user);
                newItem.setAddedDate(new Date());

                cartService.createCart(newItem);
                session.setAttribute("message", "Item added to your cart!");
            }

            // 9. Refresh cart items for display
            List<ShoppingCart> cartItems = cartService.getCartItemsByUser(user);
            request.setAttribute("cartItems", cartItems);
            request.getSession().setAttribute("cartItems", cartItems);
            log("Debug: " + cartItems);
            // 9.1 Calculate grand total for all items in the cart
            BigDecimal grandTotal = BigDecimal.ZERO;
            for (ShoppingCart item : cartItems) {
                quantity = item.getQuantity();
                BigDecimal price = item.getProductDetailID().getPrice();
                BigDecimal itemTotal = price.multiply(BigDecimal.valueOf(quantity));
                grandTotal = grandTotal.add(itemTotal);
            }

// Store grand total in request and session (optional)
            request.setAttribute("grandTotal", grandTotal);       // For use in JSP (this request)
            log("grandtotal: " + grandTotal);
            session.setAttribute("grandTotal", grandTotal);

        } catch (NumberFormatException e) {
            log(e.getMessage());
//            session.setAttribute("error", "Invalid input format");
        } catch (Exception e) {
            session.setAttribute("error", "Error processing cart: " + e.getMessage());
        }

        // 10. Redirect back
        String referer = request.getHeader("referer");
        response.sendRedirect(referer != null ? referer : "user/userCart.jsp");
    }

    // Helper method to read request body
}

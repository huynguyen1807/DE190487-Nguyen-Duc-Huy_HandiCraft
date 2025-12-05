package controller;


import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.List;
import model.Products;
import model.ShoppingCart;
import service.UserService;
import model.Users;
import service.CartService;
import service.WishListService;

@WebServlet("/LoginController1")
public class LoginController1 extends HttpServlet {

    private UserService userService;
    private WishListService wishService;

    @Override
    public void init() throws ServletException {
        this.userService = new UserService();
        this.wishService = new WishListService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String rememberMeParam = request.getParameter("rememberMe");

        try {
            // Lấy User
            Users user = userService.getUser(username, password);
            System.out.println("DEBUG: user = " + user);

            if (user != null) {
                // Lưu session
                HttpSession session = request.getSession();
                request.getSession().setAttribute("UserLogin", user);
                request.getSession().setAttribute("userId", user.getUserID());

                List<Products> wishlistedProducts = wishService.getWishlistedProductIds(user);
                session.setAttribute("wishlist", wishlistedProducts);

                CartService cartService = new CartService();
                List<ShoppingCart> cartItems = cartService.getCartItemsByUser(user);
                session.setAttribute("cartItems", cartItems);

                BigDecimal grandTotal = BigDecimal.ZERO;
                for (ShoppingCart item : cartItems) {
                    int qty = item.getQuantity();
                    BigDecimal price = item.getProductDetailID().getPrice(); // Assuming this is BigDecimal
                    grandTotal = grandTotal.add(price.multiply(BigDecimal.valueOf(qty)));
                }
                session.setAttribute("grandTotal", grandTotal);

                // Xử lý "Remember Me"
                handleRememberMeCookie(request, response, username, rememberMeParam);

                // Lấy role
                String role = userService.getRole(username, password);
                System.out.println("DEBUG: Role = " + role);

                if ("admin".equalsIgnoreCase(role)) {
                    response.sendRedirect("AdminServlet");
                } else if ("user".equalsIgnoreCase(role)) {
                    response.sendRedirect("home");
                } else if ("store owner".equalsIgnoreCase(role)) {
                    response.sendRedirect("owners");
                } else {
                    // Role không xác định
                    request.setAttribute("errorMessage", "Tài khoản không có quyền truy cập.");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                }

            } else {
                // Sai tên đăng nhập hoặc mật khẩu
                request.setAttribute("errorMessage", "Tên đăng nhập hoặc mật khẩu không đúng.");
                request.getRequestDispatcher("home.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Lỗi hệ thống: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Users user = (session != null) ? (Users) session.getAttribute("UserLogin") : null;

        if (user != null) {
            String role = userService.getRole(user.getUsername(), user.getPassword());

            if ("admin".equalsIgnoreCase(role)) {
                response.sendRedirect("AdminServlet");
            } else if ("user".equalsIgnoreCase(role)) {
                response.sendRedirect("home");
            } else if ("store owner".equalsIgnoreCase(role)) {
                response.sendRedirect("owners");
            } else {
                response.sendRedirect("home");
            }
            return;
        }

        // Forward to login.jsp if not logged in
        request.getRequestDispatcher("login.jsp").forward(request, response);
        String rememberedUsername = getRememberedUsername(request);
        if (rememberedUsername != null) {
            request.setAttribute("rememberedUsername", rememberedUsername);
        }
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    private void handleRememberMeCookie(HttpServletRequest request, HttpServletResponse response, String username, String rememberMeParam) {
        try {
            if (rememberMeParam != null) {
                String encodedUsername = URLEncoder.encode(username, "UTF-8");
                Cookie userCookie = new Cookie("rememberUser", encodedUsername);
                userCookie.setMaxAge(60 * 60 * 24 * 30); // 30 ngày
                userCookie.setPath(request.getContextPath() + "/");
                response.addCookie(userCookie);
            } else {
                Cookie userCookie = new Cookie("rememberUser", "");
                userCookie.setMaxAge(0);
                userCookie.setPath(request.getContextPath() + "/");
                response.addCookie(userCookie);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String getRememberedUsername(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("rememberUser".equals(cookie.getName())) {
                    String encodedUsername = cookie.getValue();
                    if (encodedUsername != null && !encodedUsername.isEmpty()) {
                        try {
                            return URLDecoder.decode(encodedUsername, "UTF-8");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        return null;
    }
}

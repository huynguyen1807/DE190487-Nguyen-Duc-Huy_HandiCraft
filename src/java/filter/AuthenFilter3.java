//package filter;
//
//import java.io.IOException;
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebFilter;
//import jakarta.servlet.http.*;
//import model.Users;
//
//@WebFilter(filterName = "AuthenFilter3", urlPatterns = {"/*"})
//public class AuthenFilter3 implements Filter {
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
//            throws IOException, ServletException {
//        HttpServletRequest req = (HttpServletRequest) request;
//        HttpServletResponse res = (HttpServletResponse) response;
//        String uri = req.getRequestURI();
//        String contextPath = req.getContextPath();
//        String path = uri.substring(contextPath.length());
//
//        // Cho phép truy cập tài nguyên tĩnh
//        if (path.matches(".*(\\.css|\\.js|\\.png|\\.jpg|\\.gif|\\.woff|\\.svg)$")) {
//            chain.doFilter(request, response);
//            return;
//        }
//
//        // Cho phép các trang public
//        if (path.equals("/login.jsp") || path.equals("/LoginController1")) {
//            chain.doFilter(request, response);
//            return;
//        }
//
//        HttpSession session = req.getSession(false);
//        Users user = (session != null) ? (Users) session.getAttribute("UserLogin") : null;
//
//        // Nếu chưa đăng nhập, chuyển về login
//        if (user == null) {
//            res.sendRedirect(contextPath + "/login.jsp");
//            return;
//        }
//
//        String role = (user.getRoleID() != null) ? user.getRoleID().getRoleName() : null;
//
//        // Admin: truy cập mọi thứ
//        if ("admin".equalsIgnoreCase(role)) {
//            chain.doFilter(request, response);
//            return;
//        }
//
//        // User: cho phép truy cập các endpoint của user
//        if ("user".equalsIgnoreCase(role)) {
//            if (path.equals("/users")
//                    || path.equals("/ProductServlet")
//                    || // ✅ Added new allowed path
//                    path.startsWith("/product/")
//                    || path.startsWith("/cart/")
//                    || path.equals("/Products")
//                    || path.equals("/carts")
//                    || path.equals("/CheckoutServlet")
//                    || path.equals("/cart/success.jsp")
//                    || path.equals("/home.jsp")
//                    ||path.equals("/UserServlet")
//                    || path.equals("/user/user.jsp")
//                    || path.equals("CartServlet")
//                    || path.equals("/user/userCart.jsp"))
//            
//                    {
//                chain.doFilter(request, response);
//                return;
//            } else {
//                res.sendRedirect(contextPath + "/login.jsp");
//                return;
//            }
//        }
//
//        // Store owner: cho phép truy cập các endpoint của store owner
//        if ("store owner".equalsIgnoreCase(role)) {
//            if (path.equals("/owners")
//                    || // Thêm endpoint này
//                    path.startsWith("/owner/")) { // Và các endpoint khác của owner
//                chain.doFilter(request, response);
//                return;
//            } else {
//                res.sendRedirect(contextPath + "/login.jsp");
//                return;
//            }
//        }
//
//        // Nếu không thuộc các trường hợp trên
//        res.sendRedirect(contextPath + "/login.jsp");
//    }
//}

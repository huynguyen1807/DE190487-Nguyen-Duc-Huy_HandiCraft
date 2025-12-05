package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.Products;
import model.Users;
import service.WishListService;

@WebServlet(name = "UserServlet", urlPatterns = {"/UserServlet"})
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy tham số action từ URL
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        Users currentUser = (Users) session.getAttribute("UserLogin");
        // Điều hướng tùy theo action
        if ("orders".equalsIgnoreCase(action)) {
            request.getRequestDispatcher("/user/orders.jsp").forward(request, response);
        } else if ("rank".equalsIgnoreCase(action)) {
            request.getRequestDispatcher("/user/rank.jsp").forward(request, response);
        } else if ("wishlist".equalsIgnoreCase(action)) {
            if (currentUser == null) {
                response.sendRedirect("login.jsp");
                return;
            }
            WishListService wishService = new WishListService();
            List<Products> fullWishlist = wishService.getWishlistedProductIds(currentUser); // All products

            // Pagination
            int pageSize = 8; // Show 8 items per page
            int page = 1;

            String pageParam = request.getParameter("page");
            if (pageParam != null) {
                try {
                    page = Integer.parseInt(pageParam);
                } catch (NumberFormatException e) {
                    page = 1; // fallback
                }
            }

            int totalItems = fullWishlist.size();
            int totalPages = (int) Math.ceil((double) totalItems / pageSize);

            // Compute sublist bounds
            int fromIndex = Math.max((page - 1) * pageSize, 0);
            int toIndex = Math.min(fromIndex + pageSize, totalItems);

            List<Products> pagedWishlist = fullWishlist.subList(fromIndex, toIndex);

            // Set attributes
            request.setAttribute("wishlist", pagedWishlist);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);

            request.getRequestDispatcher("user/userWishlist.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/user/user.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Có thể mở rộng xử lý POST sau
        doGet(request, response);
    }

    @Override
    public String getServletInfo() {
        return "UserServlet điều hướng giữa user.jsp, orders.jsp và rank.jsp";
    }
}

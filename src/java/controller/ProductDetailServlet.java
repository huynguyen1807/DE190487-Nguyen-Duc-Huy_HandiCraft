/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import model.Feedback;
import model.ProductDetail;
import model.Products;
import service.AIParser;
import service.AIService;
import service.ProductService;

/**
 *
 * @author doanc
 */
public class ProductDetailServlet extends HttpServlet {

    private AIService aiService;

    @Override
    public void init() throws ServletException {
        aiService = new AIService();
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
            out.println("<title>Servlet ProductDetailServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductDetailServlet at " + request.getContextPath() + "</h1>");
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
        try {
            // Get product ID from request parameter
            String idParam = request.getParameter("id");
            if (idParam == null || idParam.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/ProductServlet?error=Missing+product+ID");
                return;
            }

            int productId;
            try {
                productId = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/ProductServlet?error=Invalid+product+ID+format");
                return;
            }

            // --- Pagination Logic Start ---
            int currentPage = 1; // Default current page
            int recordsPerPage = 5; // Number of reviews per page

            String pageParam = request.getParameter("page");
            if (pageParam != null && !pageParam.trim().isEmpty()) {
                try {
                    currentPage = Integer.parseInt(pageParam);
                } catch (NumberFormatException e) {
                    currentPage = 1;
                }
            }

            // Fetch product and ALL feedback from services
            ProductService productService = new ProductService();
            Products product = productService.findByIdWithDetails(productId);

            if (product == null) {
                response.sendRedirect(request.getContextPath() + "/ProductServlet?error=Product+not+found");
                return;
            }

            // === AI Recommendation Block ===
//            String aiResponse = aiService.recommendByProductAi(productId);
//            AIParser aiParser = new AIParser(productService);
//            List<Products> relatedRecommendations = aiParser.parseRelatedRecommendations(aiResponse);
//            request.setAttribute("relatedRecommendations", relatedRecommendations);
            // === End AI Recommendation Block ===

            // Get ALL feedback/reviews for this product
            List<Feedback> allProductFeedback = productService.findAllFeedbackWithFullDetails().stream()
                    .filter(feedback -> feedback.getProductID().getProductID() == productId)
                    .collect(Collectors.toList());

            int totalReviews = allProductFeedback.size();
            int totalPages = (int) Math.ceil((double) totalReviews / recordsPerPage);

            if (currentPage < 1) {
                currentPage = 1;
            } else if (currentPage > totalPages && totalPages > 0) {
                currentPage = totalPages;
            }

            int startIndex = (currentPage - 1) * recordsPerPage;
            int endIndex = Math.min(startIndex + recordsPerPage, totalReviews);

            List<Feedback> paginatedFeedback = allProductFeedback.subList(startIndex, endIndex);

            double averageRating = allProductFeedback.stream()
                    .mapToInt(Feedback::getRating)
                    .average()
                    .orElse(0.0);

            int[] ratingCounts = new int[5];
            for (Feedback feedback : allProductFeedback) {
                if (feedback.getRating() >= 1 && feedback.getRating() <= 5) {
                    ratingCounts[feedback.getRating() - 1]++;
                }
            }

            Set<String> uniqueSizes = product.getProductDetailList().stream()
                    .map(ProductDetail::getSize)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toCollection(LinkedHashSet::new));

            Map<String, ProductDetail> uniqueColorMap = new LinkedHashMap<>();
            for (ProductDetail d : product.getProductDetailList()) {
                if (d.getStatus() == true && !uniqueColorMap.containsKey(d.getColor())) {
                    uniqueColorMap.put(d.getColor(), d);
                }
            }

            request.setAttribute("uniqueSizes", uniqueSizes);
            request.setAttribute("colorDetailMap", uniqueColorMap);
            request.setAttribute("product", product);
            request.setAttribute("productFeedback", paginatedFeedback);
            request.setAttribute("averageRating", averageRating);
            request.setAttribute("feedbackCount", totalReviews);
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("recordsPerPage", recordsPerPage);
            request.setAttribute("ratingCounts", ratingCounts);
            RequestDispatcher dispatcher = request.getRequestDispatcher("user/productDetail.jsp");
            dispatcher.forward(request, response);

        } catch (Exception ex) {
            ex.printStackTrace();
            request.setAttribute("errorMessage", "Unexpected error occurred while loading product.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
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
        HttpSession session = request.getSession();
        model.Users currentUser = (model.Users) session.getAttribute("UserLogin");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // Lấy dữ liệu từ form
            int productId = Integer.parseInt(request.getParameter("productID"));
            int rating = Integer.parseInt(request.getParameter("rating"));
            String message = request.getParameter("message");

            // Tạo feedback
            model.Feedback fb = new model.Feedback();
            fb.setProductID(new model.Products(productId));
            fb.setUserID(currentUser);
            fb.setRating(rating);
            fb.setMessage(message);
            fb.setDate(new java.sql.Timestamp(System.currentTimeMillis()));

            // Gọi Service để insert
            ProductService productService = new ProductService();
            productService.addFeedback(fb);

            // Redirect về trang chi tiết sản phẩm
            response.sendRedirect("ProductDetailServlet?id=" + productId + "#reviews");

        } catch (Exception ex) {
            ex.printStackTrace();
            request.setAttribute("error", "Submit review failed.");
            doGet(request, response); // fallback lại doGet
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

package controller;

import model.Products;
import service.ProductService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Users;
import service.WishListService;

@WebServlet(name = "ProductServlet", urlPatterns = {"/Products"})
public class ProductServlet extends HttpServlet {

    private ProductService productService;
    private WishListService wishService;

    @Override
    public void init() throws ServletException {
        productService = new ProductService();
        wishService = new WishListService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }
        Users currentUser = (Users) request.getSession().getAttribute("UserLogin");
        String keyword = request.getParameter("keyword");
        if (keyword != null && !keyword.trim().isEmpty()) {
            List<Products> searchResults = productService.searchByKeyword(keyword.trim());

            request.setAttribute("listProducts", searchResults);
            request.setAttribute("totalProducts", searchResults.size());
            request.setAttribute("currentPage", 1);
            request.setAttribute("totalPages", 1);

            // Bổ sung filter mặc định (nếu không sẽ báo null ở JSP)
            request.setAttribute("sortParam", "default");
            request.setAttribute("categoryCounts", productService.findCategories());
            request.setAttribute("colors", productService.getColors());
            request.setAttribute("sizes", productService.getSizesWithCount());

            request.getRequestDispatcher("user/productView.jsp").forward(request, response);
            return;
        }
        List<Products> wishlistedIds = new ArrayList<>(wishService.getWishlistedProductIds(currentUser));
        request.setAttribute("wishlistedProductIds", wishlistedIds);
        switch (action) {
            case "create":
                showCreateForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "showDeleteConfirm":
                showDeleteConfirm(request, response);
                break;
            default: {
                try {
                    listProducts(request, response);
                } catch (SQLException ex) {
                    Logger.getLogger(ProductServlet.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }

        switch (action) {
            case "create":
                createProduct(request, response);
                break;
            case "update":
                updateProduct(request, response);
                break;
            case "delete":
                deleteProduct(request, response);
                break;
            default:
                response.sendRedirect("ProductServlet");
        }
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        String sortParam = request.getParameter("sort");
        String category = request.getParameter("category");
        String color = request.getParameter("color");
        String size = request.getParameter("size");
        if (category != null && category.trim().isEmpty()) {
            category = null;
        }
        if (color != null && color.trim().isEmpty()) {
            color = null;
        }
        if (size != null && size.trim().isEmpty()) {
            size = null;
        }
        if (sortParam == null || sortParam.trim().isEmpty()) {
            sortParam = "default";
        }
        if (sortParam == null) {
            sortParam = "default";
        }

// Initialize service
        ProductService productService = new ProductService();
        List<Products> filteredProducts = productService.getFilteredProducts(category, color, size, sortParam);

// Apply sorting
        switch (sortParam) {
            case "price_asc":
                filteredProducts.sort(Comparator.comparing(
                        p -> (p.getProductDetailList() != null && !p.getProductDetailList().isEmpty())
                        ? p.getProductDetailList().get(0).getPrice()
                        : BigDecimal.ZERO
                ));
                break;
            case "price_desc":
                filteredProducts.sort(Comparator.comparing(
                        p -> (p.getProductDetailList() != null && !p.getProductDetailList().isEmpty())
                        ? p.getProductDetailList().get(0).getPrice()
                        : BigDecimal.ZERO,
                        Comparator.reverseOrder()
                ));
                break;
            case "name_asc":
                filteredProducts.sort(Comparator.comparing(Products::getName, String.CASE_INSENSITIVE_ORDER));
                break;
            case "name_desc":
                filteredProducts.sort(Comparator.comparing(Products::getName, String.CASE_INSENSITIVE_ORDER).reversed());
                break;
        }

// Pagination
        int page = 1, pageSize = 16;
        try {
            page = Integer.parseInt(request.getParameter("page"));
            if (page < 1) {
                page = 1;
            }
        } catch (NumberFormatException ignored) {
        }

        int totalProducts = filteredProducts.size();
        int totalPages = (int) Math.ceil((double) totalProducts / pageSize);
        if (totalPages == 0) {
            totalPages = 1;
        }
        if (page > totalPages) {
            page = totalPages;
        }

        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, totalProducts);
        List<Products> listProducts = new ArrayList<>(filteredProducts.subList(start, end));

// Load filter options
        List<Object[]> categoryCounts = productService.findCategories();
        List<String> colors = productService.getColors();
        List<Object[]> sizes = productService.getSizesWithCount();

// Set attributes
        request.setAttribute("categoryCounts", categoryCounts);
        request.setAttribute("colors", colors);
        request.setAttribute("sizes", sizes);
        request.setAttribute("sortParam", sortParam);
        request.setAttribute("totalProducts", totalProducts);
        request.setAttribute("listProducts", listProducts);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);

// Forward to JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("user/productView.jsp");
        dispatcher.forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("product/createProduct.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Products product = productService.getProductById(id);
        request.setAttribute("product", product);
        request.getRequestDispatcher("product/editProduct.jsp").forward(request, response);
    }

    private void showDeleteConfirm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Products product = productService.getProductById(id);
        request.setAttribute("product", product);
        request.getRequestDispatcher("product/deleteProduct.jsp").forward(request, response);
    }

    private void createProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        request.setCharacterEncoding("UTF-8");

//        String name = request.getParameter("name");
//        BigDecimal price = new BigDecimal(request.getParameter("price"));
//        String description = request.getParameter("description");
//        int stock = Integer.parseInt(request.getParameter("stock"));
//        boolean status = request.getParameter("status") != null;
//        Products product = new Product();
//        product.setName(name);
//        product.setPrice(price);
//        product.setDescription(description);
//        product.setStock(stock);
//        product.setStatus(status);
//        product.setImportDate(new Timestamp(new Date().getTime())); // now
//        productService.createProduct(product);
        response.sendRedirect("ProductServlet");
    }

    private void updateProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        request.setCharacterEncoding("UTF-8");
//
//        int id = Integer.parseInt(request.getParameter("id"));
//        String name = request.getParameter("name");
//        BigDecimal price = new BigDecimal(request.getParameter("price"));
//        String description = request.getParameter("description");
//        int stock = Integer.parseInt(request.getParameter("stock"));
//        boolean status = request.getParameter("status") != null;
//
//        Product product = productService.getProductById(id);
//        if (product != null) {
//            product.setName(name);
//            product.setPrice(price);
//            product.setDescription(description);
//            product.setStock(stock);
//            product.setStatus(status);
//
//            productService.updateProduct(product);
//        }

        response.sendRedirect("ProductServlet");
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        productService.deleteProduct(id);
        response.sendRedirect("ProductServlet");
    }
}

package controller;

import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.File;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.ArrayList;
import model.Categories;
import model.Feedback;
import model.ProductDetail;
import model.Products;
import model.Users;
import service.ProductService;

@MultipartConfig
@WebServlet(name = "ProductOwnerSerlvet", urlPatterns = {"/ProductOwnerServlet"})
public class ProductOwnerSerlvet extends HttpServlet {

    private ProductService productService;

    @Override
    public void init() throws ServletException {
        productService = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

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
            default:
                listProducts(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println(action);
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
            case "deleteDetail":
                deleteProductDetail(request, response);
                break;
            case "addDetail":
                addProductDetail(request, response);
                break;

            default:
                response.sendRedirect("ProductOwnerServlet?action=list");
                break;
        }
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Users currentUser = (Users) session.getAttribute("UserLogin");

        String sortParam = request.getParameter("sort") != null ? request.getParameter("sort") : "default";
        String categoryParam = request.getParameter("category");
        if (categoryParam != null && categoryParam.trim().isEmpty()) {
            categoryParam = null;
        }

        String searchParam = request.getParameter("search");
        if (searchParam != null && searchParam.trim().isEmpty()) {
            searchParam = null;
        }

        // Lọc sản phẩm theo category và sort
        List<Products> listProducts = productService.getFilteredProducts(categoryParam, null, null, sortParam);

        // Chỉ lấy sản phẩm thuộc user hiện tại
        if (currentUser != null) {
            listProducts = listProducts.stream()
                    .filter(p -> p.getUserCode() != null
                    && currentUser.getUserCode().equals(p.getUserCode().getUserCode()))
                    .collect(Collectors.toList());
        }

        // Lọc theo tên sản phẩm nếu có search
        if (searchParam != null) {
            String keyword = searchParam.toLowerCase();
            listProducts = listProducts.stream()
                    .filter(p -> p.getName() != null && p.getName().toLowerCase().contains(keyword))
                    .collect(Collectors.toList());
        }

        // Lấy danh sách danh mục
        List<Categories> categoryList = productService.getAllCategories();

        // Phân trang đơn giản (1 trang)
        int totalProducts = listProducts.size();
        int currentPage = 1;
        int totalPages = 1;

        // Truyền dữ liệu sang JSP
        request.setAttribute("listProducts", listProducts);
        request.setAttribute("totalProducts", totalProducts);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("sortParam", sortParam);
        request.setAttribute("categoryList", categoryList);
        request.setAttribute("paramCategory", categoryParam);
        request.setAttribute("searchParam", searchParam);

        RequestDispatcher dispatcher = request.getRequestDispatcher("product/product-owner.jsp");
        dispatcher.forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lấy danh sách Categories từ ProductService
        List<Categories> categoryList = productService.getAllCategories();
        request.setAttribute("categoryList", categoryList);

        // Forward sang trang tạo sản phẩm
        request.getRequestDispatcher("product/createProduct.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int productId = Integer.parseInt(request.getParameter("id"));
            ProductService productService = new ProductService();

            // Lấy sản phẩm
            Products product = productService.getProductById(productId);

            if (product == null) {
                response.sendRedirect("ProductOwnerServlet?action=list");
                return;
            }

            // Lấy tất cả feedback liên quan đến sản phẩm
            List<Feedback> allProductFeedback = productService.findAllFeedbackWithFullDetails().stream()
                    .filter(feedback -> feedback.getProductID().getProductID() == productId)
                    .collect(Collectors.toList());

            // Tính trung bình đánh giá
            double averageRating = allProductFeedback.stream()
                    .mapToInt(Feedback::getRating)
                    .average()
                    .orElse(0.0);

            // Đếm số lượng feedback theo từng sao
            int[] ratingCounts = new int[5];
            for (Feedback feedback : allProductFeedback) {
                int rating = feedback.getRating();
                if (rating >= 1 && rating <= 5) {
                    ratingCounts[rating - 1]++;
                }
            }

            // Không phân trang trong trang edit
            int currentPage = 1;
            int totalPages = 1;
            int feedbackCount = allProductFeedback.size();

            // Truyền dữ liệu sang JSP
            request.setAttribute("product", product);
            request.setAttribute("productFeedback", allProductFeedback);
            request.setAttribute("averageRating", averageRating);
            request.setAttribute("ratingCounts", ratingCounts);
            request.setAttribute("feedbackCount", feedbackCount);
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("totalPages", totalPages);

            request.getRequestDispatcher("product/editProduct.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Lỗi khi hiển thị form chỉnh sửa sản phẩm.");
            request.getRequestDispatcher("product/product-owner.jsp").forward(request, response);
        }
    }

    private void showDeleteConfirm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Products product = productService.getProductById(id);
        request.setAttribute("product", product);
        request.getRequestDispatcher("product/deleteProduct.jsp").forward(request, response);
    }

    private void createProduct(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            System.out.println(">>> BẮT ĐẦU TẠO SẢN PHẨM");

            HttpSession session = request.getSession();
            Users currentUser = (Users) session.getAttribute("UserLogin");

            if (currentUser == null) {
                System.out.println(">>> currentUser NULL => Redirect về login.jsp");
                response.sendRedirect("login.jsp");
                return;
            }
            System.out.println(">>> currentUser = " + currentUser.getUserCode());

            // Tạo thư mục ảnh nếu chưa có
            String uploadPath = getServletContext().getRealPath("") + File.separator + "images";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            System.out.println(">>> uploadPath = " + uploadPath);

            // Lấy thông tin từ form
            String name = request.getParameter("name");
            String descriptionSummary = request.getParameter("descriptionSummary");
            String descriptonDetail = request.getParameter("descriptonDetail");
            String origin = request.getParameter("origin");

            System.out.println(">>> name = " + name);
            System.out.println(">>> descriptionSummary = " + descriptionSummary);
            System.out.println(">>> descriptonDetail = " + descriptonDetail);
            System.out.println(">>> origin = " + origin);

            // Ảnh
            Part thumbnailImgPart = request.getPart("thumbnailImg");
            String thumbnailFileName = Paths.get(thumbnailImgPart.getSubmittedFileName()).getFileName().toString();
            String thumbnailRelativePath = "images/" + thumbnailFileName;
            thumbnailImgPart.write(uploadPath + File.separator + thumbnailFileName);

            System.out.println(">>> thumbnailFileName = " + thumbnailFileName);

            // Category
            int categoryId = Integer.parseInt(request.getParameter("categoryid"));
            System.out.println(">>> categoryId = " + categoryId);

            // Detail
            String size = request.getParameter("size");
            String color = request.getParameter("color");
            int stock = Integer.parseInt(request.getParameter("stock"));
            double price = Double.parseDouble(request.getParameter("price"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            System.out.println(">>> size = " + size);
            System.out.println(">>> color = " + color);
            System.out.println(">>> stock = " + stock);
            System.out.println(">>> price = " + price);
            System.out.println(">>> status = " + status);

            // Tạo sản phẩm
            Products product = new Products();
            product.setName(name);
            product.setDescriptionSummary(descriptionSummary);
            product.setDescriptonDetail(descriptonDetail);
            product.setOrigin(origin);
            product.setThunbnailImg(thumbnailRelativePath);
            product.setImportDate(new java.util.Date());
            product.setUserCode(currentUser);

            Categories category = productService.getCategoryById(categoryId);
            product.setCategoryid(category);

            // Tạo chi tiết sản phẩm
            ProductDetail detail = new ProductDetail();
            detail.setSize(size);
            detail.setColor(color);
            detail.setStock(stock);
            detail.setPrice(new BigDecimal(price));
            detail.setProductImg(thumbnailRelativePath); // dùng chung hình
            detail.setStatus(status);
            detail.setProductID(product);

            List<ProductDetail> detailList = new ArrayList<>();
            detailList.add(detail);
            product.setProductDetailList(detailList);

            System.out.println(">>> Đang gọi createProductWithDetail()");
            productService.createProductWithDetail(product);

            System.out.println(">>> TẠO SẢN PHẨM THÀNH CÔNG");
            response.sendRedirect("ProductOwnerServlet?action=list");

        } catch (Exception e) {
            System.out.println(">>> LỖI KHI TẠO SẢN PHẨM");
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error when creating product: " + e.getMessage());
            request.getRequestDispatcher("product/createProduct.jsp").forward(request, response);
        }
    }

    private void updateProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");

        try {
            int productId = Integer.parseInt(request.getParameter("productID"));

            Products product = productService.getProductById(productId);
            if (product == null) {
                response.sendRedirect("ProductOwnerServlet?action=list");
                return;
            }

            // Cập nhật thông tin cơ bản của sản phẩm
            String name = request.getParameter("name");
            String descriptonDetail = request.getParameter("descriptionDetail");

            product.setName(name);
            product.setDescriptonDetail(descriptonDetail);

            // Cập nhật ảnh đại diện nếu người dùng upload mới
            Part thumbnailPart = request.getPart("thumbnail");
            if (thumbnailPart != null && thumbnailPart.getSize() > 0) {
                String fileName = Paths.get(thumbnailPart.getSubmittedFileName()).getFileName().toString();
                String uploadPath = getServletContext().getRealPath("") + File.separator + "images";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                String filePath = uploadPath + File.separator + fileName;
                thumbnailPart.write(filePath);

                String thumbnailRelativePath = "images/" + fileName;
                product.setThunbnailImg(thumbnailRelativePath);
            }

            // Lấy danh sách các productDetail hiện có
            List<ProductDetail> detailList = product.getProductDetailList();

            for (ProductDetail detail : detailList) {
                String idStr = String.valueOf(detail.getProductDetailID());

                // Lấy thông tin tương ứng từng chi tiết
                String size = request.getParameter("size-" + idStr);
                String color = request.getParameter("color-" + idStr);
                String priceStr = request.getParameter("price-" + idStr);
                String stockStr = request.getParameter("stock-" + idStr);

                BigDecimal price = new BigDecimal(priceStr);
                int stock = Integer.parseInt(stockStr);

                detail.setSize(size);
                detail.setColor(color);
                detail.setPrice(price);
                detail.setStock(stock);

                // Xử lý ảnh từng biến thể nếu có upload mới
                Part detailImgPart = request.getPart("detailImg-" + idStr);
                if (detailImgPart != null && detailImgPart.getSize() > 0) {
                    String detailImgName = Paths.get(detailImgPart.getSubmittedFileName()).getFileName().toString();
                    String uploadPath = getServletContext().getRealPath("") + File.separator + "images";
                    File uploadDir = new File(uploadPath);
                    if (!uploadDir.exists()) {
                        uploadDir.mkdirs();
                    }

                    String detailImgPath = uploadPath + File.separator + detailImgName;
                    detailImgPart.write(detailImgPath);

                    String relativeImgPath = "images/" + detailImgName;
                    detail.setProductImg(relativeImgPath);
                }
            }

            // Gọi service để update toàn bộ thông tin
            productService.updateProductWithDetails(product);

            response.sendRedirect("ProductOwnerServlet?action=list");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Lỗi khi cập nhật sản phẩm: " + e.getMessage());
            try {
                request.getRequestDispatcher("product/editProduct.jsp").forward(request, response);
            } catch (Exception ex) {
                ex.printStackTrace();
                response.sendRedirect("ProductOwnerServlet?action=list");
            }
        }
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        productService.deleteProduct(id);
        response.sendRedirect("ProductOwnerServlet?action=list");
    }

    private void deleteProductDetail(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            int detailID = Integer.parseInt(request.getParameter("detailID"));
            int productID = Integer.parseInt(request.getParameter("productID"));

//            productService.softDeleteProductDetail(detailID);

            response.sendRedirect("ProductOwnerServlet?action=edit&id=" + productID);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ProductOwnerServlet?action=list");
        }
    }

    private void addProductDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");

            int productId = Integer.parseInt(request.getParameter("productID"));
            String size = request.getParameter("size");
            String color = request.getParameter("color");
            int stock = Integer.parseInt(request.getParameter("stock"));
            double price = Double.parseDouble(request.getParameter("price"));
            boolean status = Boolean.parseBoolean(request.getParameter("status"));

            // Lấy ảnh biến thể nếu có
            Part detailImgPart = request.getPart("detailImg");
            String uploadPath = getServletContext().getRealPath("") + File.separator + "images";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String detailImgName = Paths.get(detailImgPart.getSubmittedFileName()).getFileName().toString();
            String detailImgPath = uploadPath + File.separator + detailImgName;
            detailImgPart.write(detailImgPath);

            String relativeImgPath = "images/" + detailImgName;

            // Lấy đối tượng product
            Products product = productService.getProductById(productId);

            // Tạo mới chi tiết
            ProductDetail newDetail = new ProductDetail();
            newDetail.setSize(size);
            newDetail.setColor(color);
            newDetail.setStock(stock);
            newDetail.setPrice(new BigDecimal(price));
            newDetail.setStatus(status);
            newDetail.setProductImg(relativeImgPath);
            newDetail.setProductID(product);

            // Gọi service để thêm
//            productService.addProductDetail(newDetail);

            // Quay lại trang chỉnh sửa sản phẩm
            response.sendRedirect("ProductOwnerServlet?action=edit&id=" + productId);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Lỗi khi thêm biến thể sản phẩm: " + e.getMessage());
            request.getRequestDispatcher("product/editProduct.jsp").forward(request, response);
        }
    }

}

package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Users;
import service.UserService;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import model.OrderDetails;
import service.OrderDetailService;

@WebServlet(name = "OwnerServlet", urlPatterns = {"/owners"})
@MultipartConfig(fileSizeThreshold = 1024 * 1024, // 1MB
        maxFileSize = 1024 * 1024 * 10, // 10MB
        maxRequestSize = 1024 * 1024 * 20) // 20MB
public class OwnerServlet extends HttpServlet {

    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Users currentOwner = (Users) session.getAttribute("UserLogin");

        if (currentOwner == null) {
            response.sendRedirect("LoginController");
            return;
        }

        OrderDetailService orderDetailService = new OrderDetailService();
        List<OrderDetails> ownerOrderDetail = orderDetailService.findOrderDetailsByOwnerUserCode(currentOwner);

        int pendingCount = 0;
        int processedCount = 0;
        int canceledCount = 0;

        for (OrderDetails od : ownerOrderDetail) {
            String status = od.getDeliveryStatus();
            if (status == null) {
                continue;
            }

            switch (status.toLowerCase()) {
                case "pending":
                case "processing":
                    pendingCount++;
                    break;
                case "shipping":
                case "delivered":
                    processedCount++;
                    break;
                case "cancelled":
                case "returned":
                    canceledCount++;
                    break;
            }
        }

        // Set counts and order detail list for all views
        request.setAttribute("pendingCount", pendingCount);
        request.setAttribute("processedCount", processedCount);
        request.setAttribute("cancelledCount", canceledCount);
        request.setAttribute("ownerOrderDetails", ownerOrderDetail);

        String action = request.getParameter("action");

        if (action == null) {
            request.getRequestDispatcher("owner.jsp").forward(request, response);
            return;
        }

        switch (action) {
            case "profile":
                request.setAttribute("user", currentOwner);
                String avatarPath = (String) session.getAttribute("avatarPath");
                if (avatarPath == null || avatarPath.isEmpty()) {
                    avatarPath = "images/default-avatar.png";
                }
                request.setAttribute("avatarPath", avatarPath);
                request.getRequestDispatcher("owner/shop-profile.jsp").forward(request, response);
                return;

            case "decoration":
                request.getRequestDispatcher("owner/shop-decoration.jsp").forward(request, response);
                return;

            default:
                request.getRequestDispatcher("owner.jsp").forward(request, response);
                return;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Users currentOwner = (Users) session.getAttribute("UserLogin");

        if (currentOwner == null) {
            response.sendRedirect("LoginController1");
            return;
        }

        String action = request.getParameter("action");
        if ("updateProfile".equals(action)) {
            updateProfile(request, response, currentOwner, session);
        } else if ("updateDecoration".equals(action)) {
            updateDecoration(request, response, currentOwner, session);
        } else {
            response.sendRedirect("owners");
        }
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response, Users owner, HttpSession session)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        String avatarPath = owner.getAvatarPath();

        Part avatarPart = request.getPart("avatar");
        if (avatarPart != null && avatarPart.getSize() > 0) {
            String fileName = extractFileName(avatarPart);
            String extension = getFileExtension(fileName);
            String uniqueFileName = UUID.randomUUID().toString() + extension;

            String uploadPath = getServletContext().getRealPath("/") + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdir();
            }

            // Xóa avatar cũ nếu có
            if (avatarPath != null && avatarPath.startsWith("uploads/")) {
                File oldFile = new File(getServletContext().getRealPath("/") + avatarPath);
                if (oldFile.exists()) {
                    oldFile.delete();
                }
            }

            avatarPart.write(uploadPath + File.separator + uniqueFileName);
            avatarPath = "uploads/" + uniqueFileName;
        }

        // Cập nhật DB qua service
        userService.updateUserProfileAndAvatar(owner, username, password, email, phone, address, avatarPath);

        // Cập nhật lại session
        Users updatedUser = userService.findUserById(owner.getUserID());
        session.setAttribute("UserLogin", updatedUser);

        request.setAttribute("message", "Cập nhật hồ sơ thành công!");
        request.setAttribute("user", updatedUser);

        String displayAvatar = updatedUser.getAvatarPath();
        if (displayAvatar == null || displayAvatar.isEmpty()) {
            displayAvatar = "images/default-avatar.png";
        }
        request.setAttribute("avatarPath", displayAvatar);

        request.getRequestDispatcher("owner/shop-profile.jsp").forward(request, response);
    }

    private void updateDecoration(HttpServletRequest request, HttpServletResponse response, Users owner, HttpSession session)
            throws ServletException, IOException {

        String uploadPath = getServletContext().getRealPath("/") + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        String bannerPath = owner.getBannerPath();

        for (Part part : request.getParts()) {
            String fileName = extractFileName(part);
            if (fileName != null && !fileName.isEmpty()) {
                String extension = getFileExtension(fileName);
                String uniqueFileName = UUID.randomUUID().toString() + extension;
                part.write(uploadPath + File.separator + uniqueFileName);

                if (part.getName().equals("banner")) {
                    // Xóa banner cũ
                    if (bannerPath != null && bannerPath.startsWith("uploads/")) {
                        File oldFile = new File(getServletContext().getRealPath("/") + bannerPath);
                        if (oldFile.exists()) {
                            oldFile.delete();
                        }
                    }
                    bannerPath = "uploads/" + uniqueFileName;
                }
            }
        }

        userService.updateBanner(owner, bannerPath);

        Users updatedUser = userService.findUserById(owner.getUserID());
        session.setAttribute("UserLogin", updatedUser);

        request.setAttribute("bannerPath", updatedUser.getBannerPath());
        request.setAttribute("message", "Cập nhật trang trí thành công!");

        request.getRequestDispatcher("owner/shop-decoration.jsp").forward(request, response);
    }

    private String extractFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return new File(token.substring(token.indexOf("=") + 2, token.length() - 1)).getName();
            }
        }
        return null;
    }

    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf(".");
        return (lastDot != -1) ? fileName.substring(lastDot) : "";
    }
}

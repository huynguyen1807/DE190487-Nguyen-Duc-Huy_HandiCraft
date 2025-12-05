/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import model.*;
import utils.GeminiClient;
import utils.GeminiClientBestSelling;
import utils.GeminiClientForRecommend;
import utils.GeminiClientRecommendForYou;

/**
 *
 * @author doanc
 */
public class AIService {

//    private ProductService productService; // Khai báo một trường để giữ ProductService
//    private FeedbackService feedService;
//
//    // Hàm tạo (constructor) mới cho AIService để nhận ProductService
//    public AIService(ProductService productService) {
//        this.productService = productService;
//    }
//    public AIService(FeedbackService feedService) {
//       this.feedService = feedService;
//    }
    private final ProductService productService;
    private final FeedbackService feedService;
    private final OrderDetailService detailService;
    private final CartService cartService;
    private final WishListService wishService;
    private final OrderService orderService;

    // Initialize services in constructor
    public AIService() {
        this.productService = new ProductService();
        this.feedService = new FeedbackService();
        this.detailService = new OrderDetailService();
        this.cartService = new CartService();
        this.wishService = new WishListService();
        this.orderService = new OrderService();
    }

    public String askAI(String userInput) {
        // Lấy danh sách sản phẩm từ ProductService
        List<Products> products = productService.findAllProductDetail();

        // Tạo chuỗi menuText từ danh sách sản phẩm
        StringBuilder menuTextBuilder = new StringBuilder();
        menuTextBuilder.append("Handmade Product List:\n");
        for (Products product : products) {
            // Basic product info
            menuTextBuilder.append("🛍️ Product: ").append(product.getName()).append("\n")
                    .append("ProductID: ").append(product.getProductID()).append("\n")
                    .append("📝 Description: ").append(product.getDescriptonDetail()).append("\n")
                    .append("🏷️ Category: ").append(product.getCategoryid().getName()).append("\n");

            // Append product details (sizes, colors, variations)
            if (product.getProductDetailList() != null && !product.getProductDetailList().isEmpty()) {
                menuTextBuilder.append("🔍 Variations:\n");
                for (ProductDetail detail : product.getProductDetailList()) {
                    menuTextBuilder.append("  - Size: ").append(detail.getSize())
                            .append(" Product Detail ID: ").append(detail.getProductDetailID())
                            .append(", Color: ").append(detail.getColor())
                            .append(", Stock: ").append(detail.getStock())
                            .append(", Price: ").append(detail.getPrice()).append(" $\n");
                }
            }

            // Append rating if available (assuming you have a Feedback table)
            if (product.getFeedbackList() != null && !product.getFeedbackList().isEmpty()) {
                double averageRating = product.getFeedbackList().stream()
                        .mapToInt(Feedback::getRating)
                        .average()
                        .orElse(0.0);
                menuTextBuilder.append("⭐ Rating: ").append(String.format("%.1f/5", averageRating))
                        .append(" (").append(product.getFeedbackList().size()).append(" reviews)\n");
            }

            menuTextBuilder.append("\n");
        }

        String productDataForAI = menuTextBuilder.toString(); // Đổi tên biến cho rõ ràng hơn

        String productKnowledgeBase = """
        You are an enthusiastic sales assistant for a handmade craft store. Use this format for all responses:

        ✨ **Category Name** *(Unique selling point)*
        - Product (color/size): $Price - Stock info *(Special feature)*
        → Alternative suggestion if out of stock

        🔹 **When customer asks to add to cart**:
        1. First, confirm the exact product & quantity:
           → "Would you like to add [X] [Product Name] (Color/Size) to your cart?"
                                      2. THEN include THIS JSON structure:
                                                                                        ```json
                                                                                        {
                                                                                          "isCartAction": true,
                                                                                          "productId": "ProductID from the data",
                                                                                          "productDetailId: "ProductDetailId from the data",
                                                                                          "quantity": X,
                                      "name":"name from data"
                                                                                        }
                                                                                        ```
        3. Wait for explicit "Yes" or "No" from the customer.
                                      4.THEN include THIS JSON structure:
                                      ```json
                                        {
                                         "needsConfirmation": true if yes,false if no
                                        }
                                        ```
        5. Only proceed after confirmation.
                                                

        🔹 **Never auto-generate JSON** or assume quantities unless specified.
        
        🔹 **Product Catalog**:
        %s

        🔹 **Example Responses**:
        
        ❌ **Wrong (Auto JSON)**:
        "Would you like to add 1 Handmade Bracelet? ```json {...} ```"

        ✅ **Correct (Wait for confirmation)**:
        "Would you like to add 1 Handmade Couple Bracelet (Green/Small) to your cart?"
        → (Wait for customer to say "Yes" before proceeding)
        """;

        String productDataForAi = menuTextBuilder.toString();
        String prompt = String.format(productKnowledgeBase, productDataForAi)
                + "\nCustomer Question: " + userInput;

        try {
            return GeminiClient.sendPrompt(prompt);
        } catch (IOException e) {
            e.printStackTrace();  // In lỗi chi tiết lên console
            return e.getMessage(); // Trả về thông điệp lỗi chi tiết
        }
    }

    public String recommendForUser(Users user) {
        List<Products> allProducts = productService.getAllProducts();
        List<ShoppingCart> userCart = cartService.getCartItemsByUser(user);
        List<Products> userWish = wishService.getWishlistedProductIds(user);
        List<Orders> userOrder = orderService.getOrdersByUserID(user.getUserID());

        StringBuilder prompt = new StringBuilder();
        prompt.append("You are an AI assistant for a handmade product store.\n")
                .append("Your task is to recommend products to the user based on their interests, cart, wishlist, and past purchases.\n\n");

        // 🛒 Cart
        prompt.append("🛒 Products in the user's shopping cart:\n");
        for (ShoppingCart item : userCart) {
            Products p = item.getProductID();
            prompt.append("- ").append(p.getName())
                    .append(" (Category: ").append(p.getCategoryid().getName()).append(")\n")
                    .append("  Description: ").append(p.getDescriptonDetail()).append("\n");
        }
        if (userCart.isEmpty()) {
            prompt.append("- [No items in cart]\n");
        }
        prompt.append("\n");

        // ❤️ Wishlist
        prompt.append("❤️ Products in the user's wishlist:\n");
        for (Products p : userWish) {
            prompt.append("- ").append(p.getName())
                    .append(" (Category: ").append(p.getCategoryid().getName()).append(")\n")
                    .append("  Description: ").append(p.getDescriptonDetail()).append("\n");
        }
        if (userWish.isEmpty()) {
            prompt.append("- [No items in wishlist]\n");
        }
        prompt.append("\n");

        // 📦 Orders
        prompt.append("📦 Products the user has ordered in the past:\n");
        for (Orders order : userOrder) {
            for (OrderDetails detail : order.getOrderDetailsList()) {
                Products p = detail.getProductID();
                prompt.append("- ").append(p.getName())
                        .append(" (Category: ").append(p.getCategoryid().getName()).append(")\n")
                        .append("  Description: ").append(p.getDescriptonDetail()).append("\n");
            }
        }
        if (userOrder.isEmpty()) {
            prompt.append("- [No past orders]\n");
        }
        prompt.append("\n");

        // 📋 All products (optional context for AI)
        prompt.append("📋 Full product catalog to recommend from:\n");
        for (Products p : allProducts) {
            prompt.append("- ").append(p.getName()).append(" (ProductID: ").append(p.getProductID()).append(")\n")
                    .append("  Description: ").append(p.getDescriptonDetail()).append("\n")
                    .append("  Category: ").append(p.getCategoryid().getName()).append("\n\n");
        }

        prompt.append("👉 Based on this data, recommend 3-5 products the user may like.\n")
                .append("Use the following format for your recommendation:\n")
                .append("ID: [ProductID]\n");
        
        String prompted = prompt.toString();
        try {
            return GeminiClientRecommendForYou.sendPrompt(prompted); // Or however you call your AI model
        } catch (IOException e) {
            e.printStackTrace();
            return e.getMessage();
        }
    }

    public String recommendByProductAi(int productId) {
        Products currentProduct = productService.getProductById(productId);
        List<Products> allProducts = productService.getAllProducts();

        StringBuilder menuTextBuilder = new StringBuilder();
        menuTextBuilder.append("You are recommending handmade products based on the following product:\n\n");
        menuTextBuilder.append("🛍️ Current Product: ").append(currentProduct.getName()).append("\n")
                .append("ProductID: ").append(currentProduct.getProductID()).append("\n")
                .append("📝 Description: ").append(currentProduct.getDescriptonDetail()).append("\n")
                .append("🏷️ Category: ").append(currentProduct.getCategoryid().getName()).append("\n\n");

        menuTextBuilder.append("Here are other available handmade products for your consideration:\n");

        for (Products product : allProducts) {
            if (product.getProductID() == productId) {
                continue; // skip current product
            }
            menuTextBuilder.append("🛍️ Product: ").append(product.getName()).append("\n")
                    .append("ProductID: ").append(product.getProductID()).append("\n")
                    .append("📝 Description: ").append(product.getDescriptonDetail()).append("\n")
                    .append("🏷️ Category: ").append(product.getCategoryid().getName()).append("\n\n");
        }
        menuTextBuilder.append("Please recommend the top 5 products that are most relevant to the current product based on category and description si  milarity."
                + " Do not recommend the product that has been bought, in the cart or wish listed \n")
                .append("Use the following format for your recommendation:\n")
                .append("ID: [ProductID]\n");
        String prompt = menuTextBuilder.toString();

        try {
            return GeminiClientForRecommend.sendPrompt(prompt); // Or however you call your AI model
        } catch (IOException e) {
            e.printStackTrace();
            return e.getMessage();
        }
    }

    public String bestSellingAI() {
        List<OrderDetails> details = detailService.findAll();
        StringBuilder promptBuilder = new StringBuilder();
        promptBuilder.append("From the following order data, please identify the top 10 best-selling handmade products based on total quantity sold. ")
                .append("Please present the results in the following format for each product:\n\n")
                .append("**Product Name (ID: <id>):**\n")
                .append("Quantity Sold: <number>\n")
                .append("Description: <short summary>\n\n");
        for (OrderDetails detail : details) {
            Products product = detail.getProductID(); // assumes you have getProduct() in OrderDetails
            int quantity = detail.getQuantity();

            promptBuilder.append("Product ID: ").append(product.getProductID()).append("\n")
                    .append("Name: ").append(product.getName()).append("\n")
                    .append("Quantity Sold: ").append(quantity).append("\n")
                    .append("Description: ").append(product.getDescriptonDetail()).append("\n\n");
        }
        String prompt = promptBuilder.toString();
        try {
            return GeminiClientBestSelling.sendPrompt(prompt);  // Or however you're calling Gemini
        } catch (IOException e) {
            e.printStackTrace();
            return e.getMessage();
        }

    }

    public String recommendPopularAi() {
        // Get all products and feedback
        List<Feedback> feedbackList = feedService.getFeedback();
        List<Products> products = productService.findAllProductDetail();

        // Create a popularity score combining rating and review count
        Map<Products, Double> popularityScores = new HashMap<>();
        Map<Products, Double> averageRatings = feedbackList.stream()
                .filter(f -> f != null && f.getProductID() != null && f.getRating() != null)
                .collect(Collectors.groupingBy(
                        Feedback::getProductID,
                        Collectors.averagingInt(Feedback::getRating)
                ));

        Map<Products, Long> reviewCounts = feedbackList.stream()
                .filter(f -> f != null && f.getProductID() != null)
                .collect(Collectors.groupingBy(
                        Feedback::getProductID,
                        Collectors.counting()
                ));

        // Calculate popularity score (weighted average)
        for (Products product : products) {
            double avgRating = averageRatings.getOrDefault(product, 0.0);
            long count = reviewCounts.getOrDefault(product, 0L);
            // Popularity formula: (Rating * 2) + log(ReviewCount) 
            // (adjust weights as needed)
            double popularity = (avgRating * 2) + (count > 0 ? Math.log(count) : 0);
            popularityScores.put(product, popularity);
        }

        // Sort products by popularity
        List<Products> popularProducts = products.stream()
                .sorted(Comparator.comparingDouble(p -> -popularityScores.getOrDefault(p, 0.0)))
                .limit(10) // Get top 5 most popular products
                .collect(Collectors.toList());
        System.out.println("\n=== TOP 10 POPULAR PRODUCTS ===");
        popularProducts.forEach(p
                -> System.out.printf("%s (ID: %d) - Popularity: %.2f%n",
                        p.getName(),
                        p.getProductID(),
                        popularityScores.getOrDefault(p, 0.0))
        );
        // Build AI prompt with popular products
        StringBuilder promptBuilder = new StringBuilder();
        promptBuilder.append("Recommend popular handmade products based on these metrics:\n\n");

        for (Products product : popularProducts) {
            double avgRating = averageRatings.getOrDefault(product, 0.0);
            long count = reviewCounts.getOrDefault(product, 0L);

            promptBuilder.append("Product: ").append(product.getName()).append("\n")
                    .append("ID: ").append(product.getProductID()).append("\n")
                    .append("Average Rating: ").append(String.format("%.1f/5", avgRating)).append("\n")
                    .append("Review Count: ").append(count).append("\n")
                    .append("Popularity Score: ").append(String.format("%.2f", popularityScores.get(product))).append("\n")
                    .append("Description: ").append(product.getDescriptonDetail()).append("\n\n");
        }

        promptBuilder.append("Based on this product data, recommend the top 10 products to customers. ")
                .append("For each product, output in the following format on a new line: ")
                .append("ID: [ProductID], Rating: [AverageRating], Reason: [short sentence why it's popular]. ")
                .append("Only output the structured list — do not add extra explanation.");

        try {
            return GeminiClientForRecommend.sendPrompt(promptBuilder.toString());
        } catch (IOException e) {
            e.printStackTrace();
            return "Error generating recommendations: " + e.getMessage();
        }
    }
}

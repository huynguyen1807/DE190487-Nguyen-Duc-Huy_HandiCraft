package controller;

import static com.google.api.client.json.webtoken.JsonWebSignature.parser;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import service.ProductService;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import model.Products;
import model.Users;
import service.AIParser;
import service.AIService;

@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    private ProductService productService;
    private AIService aiService;

    @Override
    public void init() throws ServletException {
        productService = new ProductService();
        aiService = new AIService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Users currentUser = (Users) session.getAttribute("UserLogin");
      String recommendationText = aiService.recommendPopularAi();
String bestSellingText = aiService.bestSellingAI();  // <-- Add this line if you have a method for best-sellers
//
            String recommendUserPrompt = aiService.recommendForUser(currentUser);
            AIParser aiParser = new AIParser(productService);
            List<Products> recommendForUser = aiParser.parseRelatedRecommendations(recommendUserPrompt);
            request.setAttribute("recommendForUser", recommendForUser);
        // 2. Initialize parser

        // 3. Parse recommendations (Ratings)
        Map<Products, Double> recommendationsMap = aiParser.parseRecommendations(recommendationText);
        request.setAttribute("recommendationsMap", recommendationsMap);
//
//        // 4. Parse best-sellers (Quantities)
        Map<Products, Integer> bestSellersMap = aiParser.parseBestSellers(bestSellingText);
        request.setAttribute("bestSellersMap", bestSellersMap);

        // 5. Forward to JSP
        request.getRequestDispatcher("home.jsp").forward(request, response);

    }
}

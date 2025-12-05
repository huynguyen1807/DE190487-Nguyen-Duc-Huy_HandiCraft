package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.AIService; // Assuming AIService is in the 'service' package
import java.io.BufferedReader;
import java.io.IOException;
import com.google.gson.Gson; // Ensure Gson is added to your project dependencies
import jakarta.servlet.annotation.WebServlet;
import service.ProductService;

@WebServlet("/chat")
public class ChatBoxController extends HttpServlet {

    private final Gson gson = new Gson();
    private AIService aiService;

    private static class ChatRequest {

        String message;
    }

    @Override
    public void init() throws ServletException {
        // Initialize dependencies manually
        this.aiService = new AIService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/plain;charset=UTF-8");

        try (BufferedReader reader = request.getReader()) {
            ChatRequest chatRequest = gson.fromJson(reader, ChatRequest.class);

            if (chatRequest == null || chatRequest.message == null) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("Invalid request format");
                return;
            }

            String aiReply = aiService.askAI(chatRequest.message);
            response.getWriter().write(aiReply);

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

}

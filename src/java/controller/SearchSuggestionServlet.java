/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import service.ProductService;

/**
 *
 * @author Admin
 */
@WebServlet(name = "SearchSuggestionServlet", urlPatterns = {"/SearchSuggestionServlet"})

public class SearchSuggestionServlet extends HttpServlet {
    private ProductService productService;

    @Override
    public void init() {
        productService = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String query = request.getParameter("query");
        response.setContentType("application/json");
        List<String> suggestions = new ArrayList<>();

        if (query != null && !query.trim().isEmpty()) {
            suggestions = productService.getSuggestions(query.trim());
        }

        PrintWriter out = response.getWriter();
        out.print(new com.google.gson.Gson().toJson(suggestions));
        out.flush();
    }
}
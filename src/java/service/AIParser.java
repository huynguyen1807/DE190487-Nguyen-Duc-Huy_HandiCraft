/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.regex.*;
import java.util.*;
import model.Products; // Your Products class
import service.ProductService;

public class AIParser {

    private ProductService productService;

    public AIParser(ProductService productService) {
        this.productService = productService;
    }

    public Map<Products, Double> parseRecommendations(String text) {
        Map<Products, Double> productRatingMap = new LinkedHashMap<>();

        // Regex pattern to extract: Product ID and rating (e.g., 4.3/5)
        String regex = "ID: (\\d+), Rating: (\\d\\.\\d)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        System.out.println("Parsing recommendations...");
        System.out.println("Text: " + text);

        while (matcher.find()) {
            int productId = Integer.parseInt(matcher.group(1));
            double avgRating = Double.parseDouble(matcher.group(2));
            System.out.println("Found ID: " + productId + ", Rating: " + avgRating);

            Products product = productService.getProductById(productId);
            if (product != null) {
                System.out.println("Product found: " + product.getName());
                productRatingMap.put(product, avgRating);
            } else {
                System.out.println("Product NOT FOUND with ID: " + productId);
            }
        }

        return productRatingMap;
    }

    public List<Products> parseRelatedRecommendations(String aiResponse) {
        List<Products> recommendedProducts = new ArrayList<>();

        // Regex to match "ID: 123"
        Pattern pattern = Pattern.compile("ID:\\s*(\\d+)");
        Matcher matcher = pattern.matcher(aiResponse);

        while (matcher.find()) {
            int productId = Integer.parseInt(matcher.group(1));
            Products product = productService.getProductById(productId);
            if (product != null) {
                recommendedProducts.add(product);
            }
        }

        return recommendedProducts;
    }

    public Map<Products, Integer> parseBestSellers(String text) {
        Map<Products, Integer> bestSellingMap = new LinkedHashMap<>();
        String regex = "\\*\\*.*?\\(ID: (\\d+)\\):\\*\\*\\s*Quantity Sold: (\\d+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        System.out.println("Parsing best-selling products...");
        System.out.println("Text:\n" + text);

        while (matcher.find()) {
            int productId = Integer.parseInt(matcher.group(1));
            int quantity = Integer.parseInt(matcher.group(2));
            System.out.println("Found ID: " + productId + ", Quantity: " + quantity);

            Products product = productService.getProductById(productId);
            if (product != null) {
                System.out.println("✔ Found product: " + product.getName());
                bestSellingMap.put(product, quantity);
            } else {
                System.out.println("✘ Product NOT FOUND with ID: " + productId);
            }
        }

        return bestSellingMap;
    }
}

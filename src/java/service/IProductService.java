package service;

import java.math.BigDecimal;
import model.Products;
import java.util.List;
import java.util.Map;
import model.Categories;
import model.Feedback;
import model.Users;

public interface IProductService {

    List<Products> getAllProducts();

    List<Products> findAllProductDetail();

    Products getProductById(int id);

    void createProduct(Products product);

    void updateProduct(Products product);

    void deleteProduct(int id);

    public List<Object[]> findCategories();

    public List<String> getColors();

    public List<Object[]> getSizesWithCount();

    public List<Products> getFilteredProducts(String category, String color, String size, String sort);

    public Products findByIdWithDetails(int id);

    public List<Feedback> findAllFeedbackWithFullDetails();

    public List<Products> getRecommendedProductsByUser(int userId);

    public List<Products> getRecommendedProducts();

    void addFeedback(Feedback feedback);

    public List<String> getSuggestions(String keyword);

    public List<Products> searchByKeyword(String keyword);

    public List<Products> findProductsByOwner(Users userCode);

    public List<Categories> getAllCategories();

    public Categories getCategoryById(int id);

    public void updateProductWithDetails(Products product);

    public void createProductWithDetail(Products product);

    public Map<Integer, BigDecimal> getMonthlySales(int year);
    public List<Object[]> getTop5BestSellers() ;
}

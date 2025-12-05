/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import model.Categories;
import model.Feedback;
import model.Products;
import model.Users;

/**
 *
 * @author doanc
 */
public interface IProductDao {

    public List<Products> findAllWithDetails();

    public List<Object[]> getCategoryNamesWithProductCount();

    public List<String> getDistinctColors();

    public List<Object[]> getSizesWithCount();

    public List<Products> getFilteredProducts(String category, String color, String size, String sort);

    public Products findByIdWithDetails(int id);

    public List<Feedback> findAllFeedbackWithDetails();

    public List<Products> getRecommendedProductsByUser(int userId);

    void insertFeedback(Feedback feedback);

    public List<String> searchProductNames(String keyword);

    public List<Products> searchProductsByKeyword(String keyword);

    public List<Products> findProductsByOwner(Users userCode);

    public List<Categories> getAllCategories();

    public void createProductWithDetail(Products product);

    public Categories getCategoryById(int id);

    public void updateProductWithDetails(Products product);

    public Map<Integer, BigDecimal> getMonthlySales(int year);

    public List<Object[]> getTop5BestSellers() ;
}

package service;

import dao.GenericDao;
import dao.ProductDao;
import java.math.BigDecimal;
import model.Products;
import java.util.List;
import java.util.Map;
import model.Categories;
import model.Feedback;
import model.Users;

public class ProductService implements IProductService {

    private final GenericDao<Products> genericDao;
    private final ProductDao productDao;

    public ProductService() {
        this.genericDao = new GenericDao<>(Products.class);
        this.productDao = new ProductDao();
    }

    @Override
    public List<Products> getAllProducts() {
        return genericDao.findAll();
    }

    @Override
    public List<Products> findAllProductDetail() {
        return productDao.findAllWithDetails();
    }

    @Override
    public Products getProductById(int id) {
        return genericDao.find(id);
    }

    @Override
    public void createProduct(Products product) {
        genericDao.create(product);
    }

    @Override
    public void updateProduct(Products product) {
        genericDao.update(product);
    }

    @Override
    public void deleteProduct(int id) {
        genericDao.delete(id);
    }

    @Override
    public List<Object[]> findCategories() {
        return productDao.getCategoryNamesWithProductCount();
    }

    @Override
    public List<String> getColors() {
        return productDao.getDistinctColors();
    }

    @Override
    public List<Object[]> getSizesWithCount() {
        return productDao.getSizesWithCount();
    }

    @Override
    public List<Products> getFilteredProducts(String category, String color, String size, String sort) {
        return productDao.getFilteredProducts(category, color, size, sort);
    }

    @Override
    public Products findByIdWithDetails(int id) {
        return productDao.findByIdWithDetails(id);
    }

    @Override
    public List<Products> findProductsByOwner(Users userCode) {
        return productDao.findProductsByOwner(userCode);
    }

    @Override
    public List<Feedback> findAllFeedbackWithFullDetails() {
        return productDao.findAllFeedbackWithDetails();
    }

    ;

    @Override
    public List<Products> getRecommendedProductsByUser(int userId) {
        return productDao.getRecommendedProductsByUser(userId);
    }

    @Override
    public List<Products> getRecommendedProducts() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void addFeedback(Feedback feedback) {
        productDao.insertFeedback(feedback);
    }

    @Override
    public List<String> getSuggestions(String keyword) {
        return productDao.searchProductNames(keyword);
    }

    @Override
    public List<Products> searchByKeyword(String keyword) {
        return productDao.searchProductsByKeyword(keyword);
    }

    @Override
    public List<Categories> getAllCategories() {
        return productDao.getAllCategories();
    }

    @Override
    public void createProductWithDetail(Products product) {
        productDao.createProductWithDetail(product);
    }

    @Override
    public Categories getCategoryById(int id) {
        return productDao.getCategoryById(id);
    }

    @Override
    public void updateProductWithDetails(Products product) {
        productDao.updateProductWithDetails(product);
    }
    @Override
    public Map<Integer, BigDecimal> getMonthlySales(int year) {
        return productDao.getMonthlySales(year);
    }
    @Override
    public List<Object[]> getTop5BestSellers() {
        return  productDao.getTop5BestSellers();
    }
}

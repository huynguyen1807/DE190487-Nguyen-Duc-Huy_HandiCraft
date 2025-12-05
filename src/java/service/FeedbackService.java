/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.FeedBackDao;
import dao.GenericDao;
import java.util.List;
import model.Feedback;

/**
 *
 * @author doanc
 */
public class FeedbackService {
    private final GenericDao<Feedback> genericDao;
    private final FeedBackDao feedbackDao = new FeedBackDao();
    
    public FeedbackService() {
        this.genericDao = new GenericDao<>(Feedback.class);
    }
    public List<Feedback> getFeedback(){
        return genericDao.findAll();
    }
    // Find all feedback for a specific product
    public List<Feedback> findByProductId(int productId) {
        return feedbackDao.findByProductId(productId);
    }
    
    // Calculate average rating for a product
    public Double calculateAverageRating(int productId) {
        return feedbackDao.calculateAverageRating(productId);
    }
    
    // Get review count for a product
    public Long getReviewCount(int productId) {
        return feedbackDao.getReviewCount(productId);
    }
    
    // Save new feedback
    public void save(Feedback feedback) {
    }
}

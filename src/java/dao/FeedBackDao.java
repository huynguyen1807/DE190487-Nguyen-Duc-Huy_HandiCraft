package dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Feedback;

public class FeedBackDao extends baseDao {
    
    // Find all feedback for a specific product
    public List<Feedback> findByProductId(int productId) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Feedback> query = em.createQuery(
                "SELECT f FROM Feedback f WHERE f.productId = :productId", 
                Feedback.class);
            query.setParameter("productId", productId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    // Calculate average rating for a product
    public Double calculateAverageRating(int productId) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Double> query = em.createQuery(
                "SELECT AVG(f.rating) FROM Feedback f WHERE f.productId = :productId", 
                Double.class);
            query.setParameter("productId", productId);
            return query.getSingleResult();
        } catch (Exception e) {
            return 0.0; // Return 0 if no ratings exist
        } finally {
            em.close();
        }
    }
    
    // Get review count for a product
    public Long getReviewCount(int productId) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(f) FROM Feedback f WHERE f.productId = :productId", 
                Long.class);
            query.setParameter("productId", productId);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
    
    // Save new feedback
    public void save(Feedback feedback) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(feedback);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
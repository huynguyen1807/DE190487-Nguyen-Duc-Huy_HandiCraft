package dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import model.Categories;
import model.Feedback;
import model.Products;
import model.Users;

public class ProductDao extends baseDao implements IProductDao {

    @Override
    public List<Products> findAllWithDetails() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT DISTINCT p FROM Products p LEFT JOIN FETCH p.productDetailList pd WHERE pd.status = 1";
            List<Products> products = em.createQuery(jpql, Products.class).getResultList();

            // Force refresh from DB
            for (Products product : products) {
                em.refresh(product); // This reloads the product and its associations from the DB
            }

            return products;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Feedback> findAllFeedbackWithDetails() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT DISTINCT f FROM Feedback f "
                    + "LEFT JOIN FETCH f.userID "
                    + "LEFT JOIN FETCH f.productID "
                    + "ORDER BY f.date DESC";

            return em.createQuery(jpql, Feedback.class)
                    .getResultList();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    @Override
    public Products findByIdWithDetails(int id) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT DISTINCT p FROM Products p "
                    + "LEFT JOIN FETCH p.productDetailList pd ON pd.status = 1 "
                    + "WHERE p.productID = :id";

            Products product = em.createQuery(jpql, Products.class)
                    .setParameter("id", id)
                    .getSingleResult();

            em.refresh(product);
            return product;
        } catch (Exception e) {
            e.printStackTrace(); // Optional: log the actual issue
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Products> findProductsByOwner(Users userCode) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT p FROM Products p WHERE p.userCode = :userCode";

            return em.createQuery(jpql, Products.class)
                    .setParameter("userCode", userCode)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Object[]> getCategoryNamesWithProductCount() {
        EntityManager em = getEntityManager();
        try {
            String sql = "SELECT c.name, COUNT(p.ProductID) "
                    + "FROM Categories c "
                    + "JOIN Products p ON p.Category_id = c.Category_id "
                    + "GROUP BY c.name";
            List<Object[]> result = em.createNativeQuery(sql).getResultList();
            return result;
        } finally {
            em.close();
        }
    }

    @Override
    public List<String> getDistinctColors() {
        EntityManager em = getEntityManager();
        try {
            String sql = "SELECT DISTINCT Color FROM ProductDetail WHERE Status = 1 AND Color IS NOT NULL";
            return em.createNativeQuery(sql).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Object[]> getSizesWithCount() {
        EntityManager em = getEntityManager();
        try {
            String sql = "SELECT Size, COUNT(*) FROM ProductDetail WHERE Status = 1 AND Size IS NOT NULL GROUP BY Size";
            return em.createNativeQuery(sql).getResultList(); // returns List<Object[]>
        } finally {
            em.close();
        }
    }

    private Comparator<Products> getComparator(String sort) {
        if ("price_asc".equals(sort)) {
            return Comparator.comparing(p
                    -> p.getProductDetailList().isEmpty() ? BigDecimal.ZERO : p.getProductDetailList().get(0).getPrice()
            );
        } else if ("price_desc".equals(sort)) {
            return Comparator.comparing((Products p)
                    -> p.getProductDetailList().isEmpty() ? BigDecimal.ZERO : p.getProductDetailList().get(0).getPrice()
            ).reversed();
        } else if ("name_asc".equals(sort)) {
            return Comparator.comparing(Products::getName, String.CASE_INSENSITIVE_ORDER);
        } else if ("name_desc".equals(sort)) {
            return Comparator.comparing(Products::getName, String.CASE_INSENSITIVE_ORDER).reversed();
        }
        return Comparator.comparing(Products::getProductID); // Default sorting
    }

    @Override
    public List<Products> getFilteredProducts(String category, String color, String size, String sort) {
        List<Products> allProducts = findAllWithDetails();

        return allProducts.stream()
                .filter(p -> category == null || p.getCategoryid() != null && category.equalsIgnoreCase(p.getCategoryid().getName()))
                .filter(p -> color == null || p.getProductDetailList().stream().anyMatch(d -> color.equalsIgnoreCase(d.getColor())))
                .filter(p -> size == null || p.getProductDetailList().stream().anyMatch(d -> size.equalsIgnoreCase(d.getSize())))
                .sorted(getComparator(sort))
                .collect(Collectors.toList());
    }

    @Override
    public List<Products> getRecommendedProductsByUser(int userId) {
        EntityManager em = getEntityManager();
        try {
            String jpqlCategory = "SELECT DISTINCT p.categoryid.categoryId "
                    + "FROM Orders o JOIN o.orderDetailsList od JOIN od.productID p "
                    + "WHERE o.userID.userID = :userId";

            List<Integer> categoryIds = em.createQuery(jpqlCategory, Integer.class)
                    .setParameter("userId", userId)
                    .getResultList();

            if (categoryIds.isEmpty()) {
                return getRecommendedProducts();
            }

            String jpql = "SELECT DISTINCT p FROM Products p LEFT JOIN FETCH p.productDetailList "
                    + "WHERE p.categoryid.categoryId IN :categoryIds "
                    + "AND p.productID NOT IN (SELECT od.productID.productID FROM Orders o JOIN o.orderDetailsList od WHERE o.userID.userID = :userId)";

            List<Products> recommendedProducts = em.createQuery(jpql, Products.class)
                    .setParameter("categoryIds", categoryIds)
                    .setParameter("userId", userId)
                    .getResultList();

            Collections.shuffle(recommendedProducts);
            return recommendedProducts.stream().limit(8).toList();
        } finally {
            em.close();
        }
    }

    private List<Products> getRecommendedProducts() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT DISTINCT p FROM Products p LEFT JOIN FETCH p.productDetailList pd WHERE pd.status = 1";
            List<Products> allProducts = em.createQuery(jpql, Products.class).getResultList();
            Collections.shuffle(allProducts);
            return allProducts.stream().limit(8).toList();
        } finally {
            em.close();
        }
    }

    @Override
    public void insertFeedback(Feedback feedback) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = null;
        try {
            tx = em.getTransaction();
            tx.begin();
            em.persist(feedback);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public List<String> searchProductNames(String keyword) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT p.name FROM Products p WHERE LOWER(p.name) LIKE :kw GROUP BY p.name";
            return em.createQuery(jpql, String.class)
                    .setParameter("kw", "%" + keyword.toLowerCase() + "%")
                    .setMaxResults(10)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Products> searchProductsByKeyword(String keyword) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT DISTINCT p FROM Products p "
                    + "LEFT JOIN FETCH p.productDetailList pd "
                    + "WHERE LOWER(p.name) LIKE :kw AND pd.status = 1";
            return em.createQuery(jpql, Products.class)
                    .setParameter("kw", "%" + keyword.toLowerCase() + "%")
                    .setMaxResults(10000)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Categories> getAllCategories() {
        EntityManager em = getEntityManager();
        try {
            return em.createNamedQuery("Categories.findAll", Categories.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void createProductWithDetail(Products product) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = null;

        try {
            tx = em.getTransaction();
            tx.begin();
            em.persist(product); // ✔ cascade đúng
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback(); // ⚠ rollback nếu lỗi
            }
            e.printStackTrace();
            throw new RuntimeException("Cannot save product with details: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public Categories getCategoryById(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Categories.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public void updateProductWithDetails(Products product) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = null;

        try {
            tx = em.getTransaction();
            tx.begin();

            // Cập nhật sản phẩm chính
            Products existingProduct = em.find(Products.class, product.getProductID());
            if (existingProduct == null) {
                throw new IllegalArgumentException("Product not found with ID: " + product.getProductID());
            }

            existingProduct.setName(product.getName());
            existingProduct.setDescriptonDetail(product.getDescriptonDetail());

            if (product.getThunbnailImg() != null) {
                existingProduct.setThunbnailImg(product.getThunbnailImg());
            }

            // Cập nhật hoặc thêm mới từng ProductDetail
            for (var detail : product.getProductDetailList()) {
                if (detail.getProductDetailID() != null && detail.getProductDetailID() > 0) {
                    // Trường hợp đã tồn tại -> cập nhật
                    var existingDetail = em.find(model.ProductDetail.class, detail.getProductDetailID());
                    if (existingDetail != null) {
                        existingDetail.setSize(detail.getSize());
                        existingDetail.setColor(detail.getColor());
                        existingDetail.setPrice(detail.getPrice());
                        existingDetail.setStock(detail.getStock());

                        if (detail.getProductImg() != null) {
                            existingDetail.setProductImg(detail.getProductImg());
                        }
                    }
                } else {
                    // Trường hợp là mới -> thêm mới
                    detail.setProductID(existingProduct); // liên kết lại với product
                    em.persist(detail);
                }
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Failed to update product with details: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public Map<Integer, BigDecimal> getMonthlySales(int year) {
        EntityManager em = getEntityManager();
        Map<Integer, BigDecimal> result = new HashMap<>();
        try {
            String jpql = "SELECT FUNCTION('MONTH', p.transactionDate), SUM(p.amount) "
                    + "FROM Payments p "
                    + "WHERE FUNCTION('YEAR', p.transactionDate) = :year "
                    + "GROUP BY FUNCTION('MONTH', p.transactionDate)";
            List<Object[]> data = em.createQuery(jpql).setParameter("year", year).getResultList();

            // Initialize all months to 0
            for (int i = 1; i <= 12; i++) {
                result.put(i, BigDecimal.ZERO);
            }

            for (Object[] row : data) {
                int month = (Integer) row[0];
                BigDecimal total = (BigDecimal) row[1];
                result.put(month, total);
            }

        } finally {
            em.close();
        }
        return result;
    }
    @Override
    public List<Object[]> getTop5BestSellers() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT od.productID.name, SUM(od.quantity) AS totalSold "
                    + "FROM OrderDetails od "
                    + "GROUP BY od.productID.name "
                    + "ORDER BY totalSold DESC";

            return em.createQuery(jpql)
                    .setMaxResults(5)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

}

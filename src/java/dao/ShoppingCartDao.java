package dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.ProductDetail;
import model.ShoppingCart;
import model.Products;
import model.Users;

/**
 * DAO class for ShoppingCart entity operations
 */
public class ShoppingCartDao extends GenericDao<ShoppingCart> {

    public ShoppingCartDao() {
        super(ShoppingCart.class);
    }

    public void deleteCartByUser(Users userId) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin(); // minimal required
            em.createQuery("DELETE FROM ShoppingCart sc WHERE sc.userID = :user")
                    .setParameter("user", userId)
                    .executeUpdate();
            em.getTransaction().commit(); // commit the changes
        } catch (Exception e) {
            e.printStackTrace();
            // Optional: rollback if needed
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    // Find all cart items for a specific user
    public List<ShoppingCart> findByUser(Users user) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<ShoppingCart> query = em.createQuery(
                    "SELECT sc FROM ShoppingCart sc WHERE sc.userID = :user",
                    ShoppingCart.class);
            query.setParameter("user", user);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public ShoppingCart findExistingCartItem(Users user, Products product, ProductDetail detail) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<ShoppingCart> query = em.createQuery(
                    "SELECT sc FROM ShoppingCart sc "
                    + "WHERE sc.userID = :user "
                    + "AND sc.productID = :product "
                    + "AND sc.productDetailID = :detail",
                    ShoppingCart.class);
            query.setParameter("user", user);
            query.setParameter("product", product);
            query.setParameter("detail", detail);

            List<ShoppingCart> results = query.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            em.close();
        }
    }

    // Find a specific cart item by user and product
    public ShoppingCart findByUserAndProduct(Users user, Products product) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<ShoppingCart> query = em.createQuery(
                    "SELECT sc FROM ShoppingCart sc WHERE sc.userID = :user AND sc.productID = :product",
                    ShoppingCart.class);
            query.setParameter("user", user);
            query.setParameter("product", product);
            List<ShoppingCart> results = query.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            em.close();
        }
    }

    // Get the count of items in user's cart
    public long getCartItemCount(Users user) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                    "SELECT COUNT(sc) FROM ShoppingCart sc WHERE sc.userID = :user",
                    Long.class);
            query.setParameter("user", user);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }

    // Get the total quantity of items in user's cart
    public int getTotalQuantity(Users user) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Integer> query = em.createQuery(
                    "SELECT SUM(sc.quantity) FROM ShoppingCart sc WHERE sc.userID = :user",
                    Integer.class);
            query.setParameter("user", user);
            Integer result = query.getSingleResult();
            return result != null ? result : 0;
        } finally {
            em.close();
        }
    }

    // Add or update item in cart
    public void addOrUpdateItem(Users user, Products product, int quantity) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            ShoppingCart existingItem = findByUserAndProduct(user, product);

            if (existingItem != null) {
                // Update existing item
                existingItem.setQuantity(existingItem.getQuantity() + quantity);
                em.merge(existingItem);
            } else {
                // Create new item
                ShoppingCart newItem = new ShoppingCart();
                newItem.setUserID(user);
                newItem.setProductID(product);
                newItem.setQuantity(quantity);
                newItem.setAddedDate(new java.util.Date());
                em.persist(newItem);
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    // Remove item from cart
    public void removeItem(ShoppingCart cartItem) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            ShoppingCart managedItem = em.merge(cartItem);
            em.remove(managedItem);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    // Clear user's cart
    public void clearCart(Users user) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            TypedQuery<ShoppingCart> query = em.createQuery(
                    "SELECT sc FROM ShoppingCart sc WHERE sc.userID = :user",
                    ShoppingCart.class);
            query.setParameter("user", user);

            List<ShoppingCart> cartItems = query.getResultList();
            for (ShoppingCart item : cartItems) {
                em.remove(em.merge(item));
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}

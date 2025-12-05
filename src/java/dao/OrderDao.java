package dao;

import java.math.BigDecimal;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Orders;

public class OrderDao extends baseDao implements IOrderDao {

    @Override
    public List<Orders> getOrdersByUserID(int userId) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT o FROM Orders o WHERE o.userID.userID = :userId ORDER BY o.orderDate DESC";
            TypedQuery<Orders> query = em.createQuery(jpql, Orders.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Lấy đơn hàng theo ID
    @Override
    public Orders getOrderById(int orderId) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Orders.class, orderId);
        } finally {
            em.close();
        }
    }

    // Lấy danh sách tất cả đơn hàng
    @Override
    public List<Orders> getAllOrders() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT o FROM Orders o ORDER BY o.orderDate DESC";
            TypedQuery<Orders> query = em.createQuery(jpql, Orders.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Thêm đơn hàng mới
    @Override
    public void insertOrder(Orders order) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(order);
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

    @Override
    public int insertOrderAndReturnId(Orders order) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(order);
            em.getTransaction().commit();
            return order.getOrderID(); // assuming @GeneratedValue exists
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return -1;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean updateOrderStatus(Orders order) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Orders existingOrder = em.find(Orders.class, order.getOrderID());
            if (existingOrder != null) {
                existingOrder.setPaymentStatus(order.getPaymentStatus());

                // ✅ Update shipping address if available
                if (order.getShippingAddress() != null && !order.getShippingAddress().isEmpty()) {
                    existingOrder.setShippingAddress(order.getShippingAddress());
                }

                // ✅ Update order date if provided
                if (order.getOrderDate() != null) {
                    existingOrder.setOrderDate(order.getOrderDate());
                }

                em.merge(existingOrder);
                em.getTransaction().commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    // Cập nhật đơn hàng
    @Override
    public void updateOrder(Orders order) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(order);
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

    // Xóa đơn hàng
    @Override
    public void deleteOrder(int orderId) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Orders order = em.find(Orders.class, orderId);
            if (order != null) {
                em.remove(order);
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

    // Tìm đơn hàng theo trạng thái thanh toán
    @Override
    public List<Orders> getOrdersByPaymentStatus(String status) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT o FROM Orders o WHERE o.paymentStatus = :status";
            TypedQuery<Orders> query = em.createQuery(jpql, Orders.class);
            query.setParameter("status", status);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Lấy đơn hàng gần nhất (theo ID lớn nhất)
    @Override
    public Orders getLatestOrder() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT o FROM Orders o ORDER BY o.orderID DESC";
            TypedQuery<Orders> query = em.createQuery(jpql, Orders.class);
            query.setMaxResults(1);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    @Override
    public int countOrders() {
        EntityManager em = getEntityManager();
        try {
            Long count = em.createQuery("SELECT COUNT(o) FROM Orders o", Long.class).getSingleResult();
            return count.intValue();
        } finally {
            em.close();
        }
    }

    @Override
    public double calculateTotalRevenue() {
        EntityManager em = getEntityManager();
        try {
            BigDecimal total = (BigDecimal) em.createQuery("SELECT SUM(o.totalAmount) FROM Orders o").getSingleResult();
            double totalValue = total != null ? total.doubleValue() : 0.0;
            return totalValue;
        } finally {
            em.close();
        }
    }

}

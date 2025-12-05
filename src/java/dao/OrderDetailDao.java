/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.OrderDetails;
import model.Users;

/**
 *
 * @author doanc
 */
public class OrderDetailDao extends baseDao {

    public List<OrderDetails> getOrderDetailsByUser(Users user) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT od FROM OrderDetails od WHERE od.orderID.userID = :user";
            TypedQuery<OrderDetails> query = em.createQuery(jpql, OrderDetails.class);
            query.setParameter("user", user);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public OrderDetails find(int id) {
        EntityManager em = getEntityManager(); // assume getEntityManager() gives you an EntityManager
        try {
            return em.find(OrderDetails.class, id); // straightforward JPA call
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

    public List<OrderDetails> findOrderDetailsByOwnerUserCode(Users userCode) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT od FROM OrderDetails od "
                    + "JOIN od.productID p "
                    + "WHERE p.userCode = :userCode";

            return em.createQuery(jpql, OrderDetails.class)
                    .setParameter("userCode", userCode)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    public List<OrderDetails> findByOrderId(int orderId) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT od FROM OrderDetails od WHERE od.orderID.orderID = :orderId";
            return em.createQuery(jpql, OrderDetails.class)
                    .setParameter("orderId", orderId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}

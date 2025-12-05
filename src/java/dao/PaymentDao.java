/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import model.Orders;
import model.Payments;

/**
 *
 * @author doanc
 */
public class PaymentDao extends baseDao {

    public List<Payments> getPaymentsByOrder(Orders order) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT p FROM Payments p WHERE p.orderID = :order";
            return em.createQuery(jpql, Payments.class)
                    .setParameter("order", order)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    public Payments getPaymentsByOrderID(int orderID) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT p FROM Payments p WHERE p.orderID.orderID = :orderID";
            return em.createQuery(jpql, Payments.class)
                    .setParameter("orderID", orderID)
                    .setMaxResults(1)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null; // No payment found
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

}

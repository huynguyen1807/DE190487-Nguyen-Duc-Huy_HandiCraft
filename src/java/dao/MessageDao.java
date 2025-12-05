/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import model.Messages;
import model.Users;

/**
 *
 * @author doanc
 */
public class MessageDao extends baseDao {

    public List<Messages> findAll() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Messages> query = em.createQuery("SELECT m FROM Messages m", Messages.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Users> getUsersChattedWith(int ownerID) {
        EntityManager em =  getEntityManager();
        try {
            TypedQuery<Users> query = em.createQuery(
                    "SELECT DISTINCT m.senderID FROM Messages m "
                    + "WHERE m.receiverID.userID = :ownerID AND m.senderID.roleID.roleName = 'User'", Users.class);
            query.setParameter("ownerID", ownerID);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // For regular user: Get shop owners the user has chatted with
    public List<Users> getShopsChattedWith(int userID) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Users> query = em.createQuery(
                    "SELECT DISTINCT m.receiverID FROM Messages m "
                    + "WHERE m.senderID.userID = :userID AND m.receiverID.roleID.roleName = 'Store Owner'", Users.class);
            query.setParameter("userID", userID);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Users> getChatSendersForOwner(int ownerId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                    "SELECT DISTINCT m.senderID FROM Messages m WHERE m.receiverID.userID = :ownerId", Users.class)
                    .setParameter("ownerId", ownerId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public void save(Messages msg) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(msg);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Messages> getChatBetween(int user1, int user2) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Messages> query = em.createQuery(
                    "SELECT m FROM Messages m WHERE "
                    + "(m.senderID.userID = :user1 AND m.receiverID.userID = :user2) OR "
                    + "(m.senderID.userID = :user2 AND m.receiverID.userID = :user1) "
                    + "ORDER BY m.timestamp", Messages.class);

            query.setParameter("user1", user1);
            query.setParameter("user2", user2);

            return query.getResultList();
        } finally {
            em.close();
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import model.Rank;
import model.Roles;
import model.Users;

/**
 *
 * @author HUNG
 */
public class UserDao extends baseDao implements IUserDao {

    @Override
    public Users getUser(String userName, String passWord) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT u FROM Users u WHERE u.username = :username AND u.password = :password";
            TypedQuery<Users> query = em.createQuery(jpql, Users.class);
            query.setParameter("username", userName);
            query.setParameter("password", passWord);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    @Override
    public String getRole(String userName, String passWord) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT u.roleID.roleName FROM Users u WHERE u.username = :username AND u.password = :password";
            TypedQuery<String> query = em.createQuery(jpql, String.class);
            query.setParameter("username", userName);
            query.setParameter("password", passWord);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    @Override
    public void insertUser(Users user) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(user);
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
    public String getLastUserCode() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT u.userCode FROM Users u ORDER BY u.userCode DESC";
            return em.createQuery(jpql, String.class)
                    .setMaxResults(1)
                    .getSingleResult(); // ví dụ: U003
        } catch (Exception e) {
            return null; // nếu chưa có user nào
        } finally {
            em.close();
        }
    }

    @Override
    public Users getUserByEmail(String email) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT u FROM Users u WHERE u.email = :email";
            TypedQuery<Users> query = em.createQuery(jpql, Users.class);
            query.setParameter("email", email);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    @Override
    public BigDecimal findPercentageByRankID(Rank rankId) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<BigDecimal> query = em.createQuery(
                    "SELECT r.percentage FROM RankDiscount r WHERE r.rankID = :rank", BigDecimal.class);
            query.setParameter("rank", rankId);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return BigDecimal.ZERO;
        } finally {
            em.close();
        }
    }

    @Override
    public Roles getRoleByName(String name) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT r FROM Roles r WHERE r.roleName = :roleName";
            TypedQuery<Roles> query = em.createQuery(jpql, Roles.class);
            query.setParameter("roleName", name);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    @Override
    public void updateRank(Users user) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            BigDecimal spent = user.getUserTotalSpent();
            System.out.println("User spent: " + spent);
            List<Rank> ranks = em.createQuery("SELECT r FROM Rank r ORDER BY r.minSpending ASC", Rank.class).getResultList();
            for (Rank r : ranks) {
                System.out.println("RankID: " + r.getRankID() + ", MinSpending: " + r.getMinSpending());
            }
            // Step 1: Query for highest matching rank
            Rank newRank = em.createQuery(
                    "SELECT r FROM Rank r WHERE r.minSpending <= :spent ORDER BY r.minSpending DESC", Rank.class)
                    .setParameter("spent", spent.setScale(2)) // Force same scale as DB column
                    .setMaxResults(1)
                    .getSingleResult();

            System.out.println("New Rank: " + newRank);
            System.out.println("User current rank: " + (user.getRankID() != null ? user.getRankID().getRankID() : "null"));

            // Step 2: Set new rank if different
            if (newRank != null && (user.getRankID() == null || !user.getRankID().getRankID().equals(newRank.getRankID()))) {
                System.out.println("Updating user rank to: " + newRank.getRankID());
                user.setRankID(newRank);
            } else {
                System.out.println("No update needed. Rank remains the same.");
            }

            // Step 3: Merge user entity
            em.merge(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    @Override
    public void updateUserProfile(Users user) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(user);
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

    @Override
    public void updateAvatarAndBanner(Users user, String avatarPath, String bannerPath) {
        EntityManager em = getEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            Users existingUser = em.find(Users.class, user.getUserID());
            if (avatarPath != null) {
                existingUser.setAvatarPath(avatarPath);
            }
            if (bannerPath != null) {
                existingUser.setBannerPath(bannerPath);
            }
            em.merge(existingUser);
            trans.commit();
        } catch (Exception e) {
            e.printStackTrace();
            trans.rollback();
        } finally {
            em.close();
        }
    }

    @Override
    public void updateUser(Users user) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(user);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
            tx.rollback();
        } finally {
            em.close();
        }
    }

    @Override
    public Users findById(int userId) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Users.class, userId);
        } finally {
            em.close();
        }
    }

    @Override
    public int countUsers() {
        EntityManager em = getEntityManager();
        try {
            Long count = em.createQuery("SELECT COUNT(u) FROM Users u", Long.class).getSingleResult();
            return count.intValue(); // Convert Long to int safely
        } finally {
            em.close();
        }
    }

    @Override
    public List<Object[]> getTop5Buyers() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT o.userID, SUM(o.totalAmount) as totalSpent "
                    + "FROM Orders o GROUP BY o.userID ORDER BY totalSpent DESC", Object[].class)
                    .setMaxResults(5)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}

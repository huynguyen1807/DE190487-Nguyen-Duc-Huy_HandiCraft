/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.Date;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Products;
import model.Users;
import model.Wishlist;

/**
 *
 * @author doanc
 */
public class WishListDao extends baseDao {

    public List<Products> getWishlistedProductIds(Users userId) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT w.productID FROM Wishlist w WHERE w.userID = :userId";
            TypedQuery<Products> query = em.createQuery(jpql, Products.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public void insert(Users user, Products product) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            Wishlist wishlist = new Wishlist();
            wishlist.setUserID(user);       // assuming your setter is named setUserID
            wishlist.setProductID(product); // assuming your setter is named setProductID
            wishlist.setAddedAt(new Date());

            em.persist(wishlist);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(Users user, Products product) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            String jpql = "SELECT w FROM Wishlist w WHERE w.userID = :user AND w.productID = :product";
            TypedQuery<Wishlist> query = em.createQuery(jpql, Wishlist.class);
            query.setParameter("user", user);
            query.setParameter("product", product);

            List<Wishlist> results = query.getResultList();
            for (Wishlist w : results) {
                em.remove(w);
            }

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

}

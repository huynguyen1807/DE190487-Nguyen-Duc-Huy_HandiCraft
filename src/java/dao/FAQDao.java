/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Faq;

/**
 *
 * @author Admin
 */


public class FAQDao extends baseDao {
    public List<Faq> findAll() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Faq> query = em.createQuery("SELECT f FROM Faq f", Faq.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}

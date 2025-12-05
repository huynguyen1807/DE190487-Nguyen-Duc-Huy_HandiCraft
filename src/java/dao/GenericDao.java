/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import static dao.baseDao.emf;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import model.Products;

/**
 *
 * @author doanc
 */
public class GenericDao<T> extends baseDao {

    private final Class<T> entityClass;



    public GenericDao(Class<T> entityClass) {

        this.entityClass = entityClass;

    }



    public List<T> findAll() {

        EntityManager em = getEntityManager();

        try {

            String query = "SELECT e FROM " + entityClass.getSimpleName() + " e";

            TypedQuery<T> tq = em.createQuery(query, entityClass);

            return tq.getResultList();

        } finally {

            em.close();

        }

    }



    public T find(Object id) {

        EntityManager em = getEntityManager();

        try {

            return em.find(entityClass, id);

        } finally {

            em.close();

        }

    }



    public void create(T entity) {

        EntityManager em = getEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {

            tx.begin();

            em.persist(entity);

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



    public void update(T entity) {

        EntityManager em = getEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {

            tx.begin();

            em.merge(entity);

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



    public void delete(Object id) {

        EntityManager em = getEntityManager();

        EntityTransaction tx = em.getTransaction();

        try {

            tx.begin();

            T entity = em.find(entityClass, id);

            if (entity != null) {

                em.remove(entity);

            }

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

}
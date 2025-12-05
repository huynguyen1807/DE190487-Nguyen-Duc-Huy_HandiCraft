package dao;


import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import model.Contact;

public class ContactDao extends baseDao {
    public void insertContact(Contact contact) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(contact);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Contact> findAll() {
        EntityManager em = getEntityManager();
        TypedQuery<Contact> query = em.createQuery("SELECT c FROM Contact c", Contact.class);
        return query.getResultList();
    }

    public void deleteContact(int id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Contact contact = em.find(Contact.class, id);
            if (contact != null) {
                em.remove(contact);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
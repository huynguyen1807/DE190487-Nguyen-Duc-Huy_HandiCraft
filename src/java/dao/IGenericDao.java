package dao;

import java.util.List;
import javax.persistence.EntityManager;

public interface IGenericDao<T> {
    EntityManager getEntityManager();

    List<T> findAll();

    T find(Object id);

    void create(T entity);

    void update(T entity);

    void delete(Object id);

    int countAll();
}

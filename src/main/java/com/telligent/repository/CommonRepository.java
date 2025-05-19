package com.telligent.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class CommonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public <T> void save(T entity) {
        entityManager.persist(entity);
    }

    public <T> T update(T entity) {
        return entityManager.merge(entity);
    }

    public <T> T findById(Class<T> clazz, Object id) {
        return entityManager.find(clazz, id);
    }

    // Dynamic search with filters using Criteria API
    public <T> List<T> search(Class<T> clazz, Map<String, Object> filters, int page, int size) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);

        List<Predicate> predicates = new ArrayList<>();
        filters.forEach((field, value) -> {
            if (value != null) {
                predicates.add(cb.equal(root.get(field), value));
            }
        });

        cq.select(root).where(predicates.toArray(new Predicate[0]));

        return entityManager.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }
}

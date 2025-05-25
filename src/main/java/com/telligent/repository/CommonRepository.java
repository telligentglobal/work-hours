package com.telligent.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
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

    public <T> T save(T entity) {
        return entityManager.merge(entity);
    }

    public <T> T findById(Class<T> clazz, Object id) {
        return entityManager.find(clazz, id);
    }

    public <T> List<T> searchWithFilters(
            Class<T> clazz,
            Map<String, Object> filters,
            String sortField,
            boolean sortAsc) {

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);

        List<Predicate> predicates = new ArrayList<>();
        for (Map.Entry<String, Object> entry : filters.entrySet()) {
            Path<Object> path = root.get(entry.getKey());
            Object value = entry.getValue();

            if (value instanceof String strVal && strVal.contains("%")) {
                predicates.add(cb.like(cb.lower(path.as(String.class)), strVal.toLowerCase()));
            } else {
                predicates.add(cb.equal(path, value));
            }
        }

        cq.select(root).where(predicates.toArray(new Predicate[0]));

        // Apply sorting
        if (sortField != null && !sortField.isEmpty()) {
            if (sortAsc) {
                cq.orderBy(cb.asc(root.get(sortField)));
            } else {
                cq.orderBy(cb.desc(root.get(sortField)));
            }
        }

        return entityManager.createQuery(cq)
                .getResultList();
    }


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

    public <T> List<T> findAll(Class<T> clazz) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        cq.select(cq.from(clazz));
        return entityManager.createQuery(cq).getResultList();
    }


}

package com.telligent.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Tuple;
import jakarta.persistence.TupleElement;
import jakarta.persistence.criteria.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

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
            Map<String,String> selectParams,
            Map<String, String> filters,
            String sortField,
            boolean sortAsc) {
        boolean isSelect = selectParams!=null && !selectParams.isEmpty();;
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        if(isSelect){
            CriteriaQuery<Tuple> cq = cb.createTupleQuery();
            Root<T> root = cq.from(clazz);
            List<Selection<?>> selectFields = selectParams.entrySet().stream()
                    .map(entry -> root.get(entry.getKey()).alias(entry.getValue()))
                    .collect(Collectors.toList());
            List<Predicate> predicates = getPredicates(filters, cb,root);
            cq.multiselect(selectFields).where(predicates.toArray(new Predicate[0]));
            if (sortField != null && !sortField.isEmpty()) {
                if (sortAsc) {
                    cq.orderBy(cb.asc(root.get(sortField)));
                } else {
                    cq.orderBy(cb.desc(root.get(sortField)));
                }
            }
            List<Tuple> tupleResult = entityManager.createQuery(cq)
                    .getResultList();
            List<T> resultList = new ArrayList<>();

            for (Tuple tuple : tupleResult) {
                Map<String, Object> rowMap = new LinkedHashMap<>();
                for (String alias : selectParams.values()) {
                    rowMap.put(alias, tuple.get(alias));
                }
                resultList.add((T) rowMap);
            }
            return resultList;
        }else{
            CriteriaQuery<T> cq = cb.createQuery(clazz);
            Root<T> root = cq.from(clazz);
            List<Predicate> predicates = getPredicates(filters, cb,root);
            cq.select(root).where(predicates.toArray(new Predicate[0]));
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
    }

    private static List<Predicate> getPredicates(Map<String, String> filters, CriteriaBuilder cb,Root root) {
        List<Predicate> predicates = new ArrayList<>();
        if(filters !=null && !filters.isEmpty()){
            for (Map.Entry<String, String> entry : filters.entrySet()) {
                Path<Object> path = root.get(entry.getKey());
                Object value = entry.getValue();

                if (value instanceof String strVal && strVal.contains("%")) {
                    predicates.add(cb.like(cb.lower(path.as(String.class)), strVal.toLowerCase()));
                } else {
                    if (Boolean.class.equals(path.getJavaType())) {
                        predicates.add(cb.equal(path, Boolean.valueOf(String.valueOf(value))));
                    }else{
                        predicates.add(cb.equal(path, value));
                    }
                }
            }
        }
        return predicates;
    }


    public <T> List<T> search(Class<T> clazz) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        Root<T> root = cq.from(clazz);
        cq.select(root);
        return entityManager.createQuery(cq)
                .getResultList();
    }

    public <T> List<T> findAll(Class<T> clazz) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(clazz);
        cq.select(cq.from(clazz));
        return entityManager.createQuery(cq).getResultList();
    }


}

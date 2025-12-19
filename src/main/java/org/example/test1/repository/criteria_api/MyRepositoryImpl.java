package org.example.test1.repository.criteria_api;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.example.test1.entity.Product;
import org.example.test1.entity.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MyRepositoryImpl implements MyUserRepository, MyProductRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Product> findAllByOrderId(Long orderId) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Product> query = criteriaBuilder.createQuery(Product.class);
        Root<Product> productRoot = query.from(Product.class);

        Predicate predicate = criteriaBuilder.and(
                criteriaBuilder.equal(productRoot.get("order").get("id"), orderId)
        );
        query.select(productRoot).where(predicate);
        return entityManager.createQuery(query).getResultList();
    }

    @Override
    public List<User> findByNameAndEmail(String name, String email) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> query = criteriaBuilder.createQuery(User.class);
        Root<User> userRoot = query.from(User.class);

        Predicate predicate = criteriaBuilder.and(
                criteriaBuilder.equal(userRoot.get("name"), name),
                criteriaBuilder.equal(userRoot.get("email"), email)
        );
        query.select(userRoot).where(predicate);
        return entityManager.createQuery(query).getResultList();
    }
}

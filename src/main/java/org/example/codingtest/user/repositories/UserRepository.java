package org.example.codingtest.user.repositories;

import jakarta.persistence.EntityManager;
import org.example.codingtest.user.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository extends SimpleJpaRepository<User, String> {

    private final EntityManager em;

    @Autowired
    public UserRepository(EntityManager entityManager) {
        super(User.class, entityManager);
        this.em = entityManager;
    }

    public List<User> findByStatus(String status) {
        return em.createQuery("select u from User u where u.status = :status", User.class)
                .setParameter("status", status)
                .getResultList();
    }
}

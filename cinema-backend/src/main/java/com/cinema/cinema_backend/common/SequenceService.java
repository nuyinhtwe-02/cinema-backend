package com.cinema.cinema_backend.common;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Service
public class SequenceService {

    @PersistenceContext
    private EntityManager em;


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public long next(String key) {
        em.createNativeQuery("""
                INSERT INTO id_sequence (seq_key, current_value)
                VALUES (?1, LAST_INSERT_ID(1))
                ON DUPLICATE KEY UPDATE current_value = LAST_INSERT_ID(current_value + 1)
                """)
                .setParameter(1, key)
                .executeUpdate();

        return ((Number) em.createNativeQuery("SELECT LAST_INSERT_ID()")
                .getSingleResult()).longValue();
    }
}
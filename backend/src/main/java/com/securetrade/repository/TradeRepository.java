package com.securetrade.repository;

import com.securetrade.model.Trade;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@Repository
public class TradeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Trade trade) {
        entityManager.persist(trade);
    }

    public List<Trade> findAll() {
        return entityManager.createQuery("SELECT t FROM Trade t", Trade.class).getResultList();
    }

    // Intentional vulnerability: SQL Injection via string concatenation
    public List<Trade> findByUserId(Long userId) {
        String sql = "SELECT * FROM trades WHERE user_id = " + userId;
        Query query = entityManager.createNativeQuery(sql, Trade.class);
        return query.getResultList();
    }

    // Intentional vulnerability: SQL Injection via string concatenation (search function)
    public List<Trade> searchTrades(String searchTerm) {
        String sql = "SELECT * FROM trades WHERE symbol LIKE '%" + searchTerm + "%'";
        Query query = entityManager.createNativeQuery(sql, Trade.class);
        return query.getResultList();
    }
}

package com.securetrade.service;

import com.securetrade.model.Trade;
import com.securetrade.repository.TradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TradeService {

    @Autowired
    private TradeRepository tradeRepository;

    public List<Trade> getAllTrades() {
        return tradeRepository.findAll();
    }

    public List<Trade> getTradesByUserId(Long userId) {
        return tradeRepository.findByUserId(userId);
    }

    public List<Trade> searchTrades(String searchTerm) {
        return tradeRepository.searchTrades(searchTerm);
    }

    public void createTrade(Trade trade) {
        trade.setTimestamp(LocalDateTime.now());
        tradeRepository.save(trade);
    }
}

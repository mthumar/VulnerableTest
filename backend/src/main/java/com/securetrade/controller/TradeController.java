package com.securetrade.controller;

import com.securetrade.model.Trade;
import com.securetrade.model.User;
import com.securetrade.service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    @Autowired
    private TradeService tradeService;

    @GetMapping
    public ResponseEntity<?> getUserTrades(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }

        User user = (User) session.getAttribute("user");
        List<Trade> trades = tradeService.getTradesByUserId(user.getId());
        return ResponseEntity.ok(trades);
    }

    @PostMapping
    public ResponseEntity<?> createTrade(@RequestBody Trade trade, HttpServletRequest request) {
        // Intentional vulnerability: No CSRF protection
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }

        User user = (User) session.getAttribute("user");
        trade.setUserId(user.getId());
        
        // Intentional vulnerability: No input validation on Trade symbol or quantity
        tradeService.createTrade(trade);
        return ResponseEntity.ok(trade);
    }

    // Intentional vulnerability: SQL Injection entry point
    @GetMapping("/search")
    public ResponseEntity<?> searchTrades(@RequestParam String q) {
        List<Trade> results = tradeService.searchTrades(q);
        return ResponseEntity.ok(results);
    }
}

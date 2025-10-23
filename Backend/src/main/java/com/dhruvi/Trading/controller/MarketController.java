package com.dhruvi.Trading.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhruvi.Trading.service.MarketDataService;

@RestController
@RequestMapping("/api/market")
public class MarketController {
    
    @Autowired
    private MarketDataService marketDataService;

    @GetMapping("/price/{symbol}")
    public ResponseEntity<Double> getPrice(@PathVariable String symbol) throws Exception{
        return ResponseEntity.ok(marketDataService.getStockPrice(symbol));
    }
}

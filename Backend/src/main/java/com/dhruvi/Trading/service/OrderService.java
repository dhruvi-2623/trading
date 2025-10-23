package com.dhruvi.Trading.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhruvi.Trading.model.Order;
import com.dhruvi.Trading.model.User;
import com.dhruvi.Trading.repository.OrderRepository;
import com.dhruvi.Trading.repository.UserRepository;

import java.util.List;

@Service
public class OrderService {

    @Autowired 
    private UserRepository userRepo;
    
    @Autowired 
    private OrderRepository orderRepo;
    
    @Autowired 
    private MarketDataService marketService;

    // Place order
    public Order placeOrder(Long userId, String symbol, int qty, String type) throws Exception {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        double currentPrice = marketService.getStockPrice(symbol);

        if (type.equalsIgnoreCase("BUY") && user.getBalance() < currentPrice * qty) {
            throw new RuntimeException("Not enough balance to place order");
        }

        Order order = new Order();
        order.setStockSymbol(symbol);
        order.setQuantity(qty);
        order.setPrice(currentPrice);
        order.setType(type);
        order.setUser(user);

        return orderRepo.save(order);
    }

    // Fetch all orders for a user
    public List<Order> getOrdersByUser(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepo.findByUser(user);
    }
}

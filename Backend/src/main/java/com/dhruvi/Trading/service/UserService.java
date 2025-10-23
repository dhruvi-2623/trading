package com.dhruvi.Trading.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhruvi.Trading.repository.UserRepository;
import com.dhruvi.Trading.model.Holding;
import com.dhruvi.Trading.model.User;
import com.dhruvi.Trading.repository.HoldingRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private HoldingRepository holdingRepo;

    // ✅ Get user by ID
    public User getUser(Long id) {
        return userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ Get portfolio (list of holdings)
    public List<Holding> getPortfolio(Long userId) {
        User user = getUser(userId);
        return holdingRepo.findByUser(user);
    }

    // ✅ Update balance (after deposit/withdraw/trade)
    public void updateBalance(Long userId, double newBalance) {
        User user = getUser(userId);
        user.setBalance(newBalance);
        userRepo.save(user);
    }

    // ✅ Add or update holding (after buy trade)
    public void addOrUpdateHolding(User user, String symbol, int qty, double price) {
        Holding holding = holdingRepo.findByUserAndStockSymbol(user, symbol);

        if (holding == null) {
            holding = new Holding();
            holding.setUser(user);
            holding.setStockSymbol(symbol);
            holding.setQuantity(qty);
            holding.setAvgBuyPrice(price);
        } else {
            int totalQty = holding.getQuantity() + qty;
            double newAvg = ((holding.getQuantity() * holding.getAvgBuyPrice()) + (qty * price)) / totalQty;
            holding.setQuantity(totalQty);
            holding.setAvgBuyPrice(newAvg);
        }

        holdingRepo.save(holding);
    }
}

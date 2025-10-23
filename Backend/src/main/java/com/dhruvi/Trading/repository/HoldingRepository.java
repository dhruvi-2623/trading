package com.dhruvi.Trading.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhruvi.Trading.model.Holding;
import com.dhruvi.Trading.model.User;

import java.util.List;

public interface HoldingRepository extends JpaRepository<Holding, Long> {
    List<Holding> findByUser(User user);
    Holding findByUserAndStockSymbol(User user, String stockSymbol);
}

package com.dhruvi.Trading.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.dhruvi.Trading.model.Order;

@Service
public class TradeNotifier {
    @Autowired 
    private SimpMessagingTemplate template;

    public void notifyTrade(Order order){
        template.convertAndSend("/topic/trades", order);
    }

}

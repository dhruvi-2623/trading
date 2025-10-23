package com.dhruvi.Trading.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;

@Service
public class MarketDataService {

    private final String API_KEY="IP3SLHC1ZQ55F5SC";
    
    public double getStockPrice(String symbol) throws Exception{
        String url = "https://www.alphavantage.co/query?function=HISTORICAL_OPTIONS&symbol=IBM"+ symbol + "&apikey=" + API_KEY;

                RestTemplate restTemplate = new RestTemplate();
        JsonNode response = restTemplate.getForObject(url, JsonNode.class);

        return response.path("Global Quote").path("05. price").asDouble();

    }
}

package com.dhruvi.Trading.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;

@Service
public class AIService {

    private final String AI_API_URL = "http://localhost:8000/predict/"; 

    public double getPrediction(String symbol) {
        RestTemplate restTemplate = new RestTemplate();
        JsonNode response = restTemplate.getForObject(AI_API_URL + symbol, JsonNode.class);
        return response.get("predicted_price").asDouble();
    }
}

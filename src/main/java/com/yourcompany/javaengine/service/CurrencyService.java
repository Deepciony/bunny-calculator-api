package com.yourcompany.javaengine.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CurrencyService {

    // Keyless endpoint, rates by https://www.exchangerate-api.com (updated once a day)
    private static final String LATEST_URL = "https://open.er-api.com/v6/latest/{base}";

    private final RestTemplate restTemplate;

    public CurrencyService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public double convert(String from, String to, double amount) {
        Double rate = getRates(from).get(to.toUpperCase());
        if (rate == null) {
            throw new IllegalArgumentException("Unknown currency: " + to);
        }
        return amount * rate;
    }

    public Map<String, Double> getAllCurrencies() {
        return getRates("USD");
    }

    @SuppressWarnings("unchecked")
    private Map<String, Double> getRates(String base) {
        Map<String, Object> response = restTemplate.getForObject(LATEST_URL, Map.class, base.toUpperCase());
        if (response == null || !"success".equals(response.get("result"))) {
            throw new IllegalStateException("Could not get exchange rates for " + base);
        }
        return ((Map<String, Number>) response.get("rates")).entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().doubleValue()));
    }
}

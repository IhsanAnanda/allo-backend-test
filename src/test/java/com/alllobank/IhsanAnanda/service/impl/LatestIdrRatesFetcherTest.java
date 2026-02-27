package com.alllobank.IhsanAnanda.service.impl;

import com.alllobank.IhsanAnanda.dto.FrankfurterLatestResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LatestIdrRatesFetcherTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private LatestIdrRatesFetcher fetcher;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(fetcher, "spreadFactor", 0.00142);
    }

    @Test
    void fetchData_shouldCalculateCorrectSpread() {
        // Arrange
        FrankfurterLatestResponse mockResponse = new FrankfurterLatestResponse();
        mockResponse.setBase("IDR");
        mockResponse.setDate("2024-01-01");
        Map<String, Double> rates = new HashMap<>();
        rates.put("USD", 0.000064235); // Approx 15568 IDR
        mockResponse.setRates(rates);

        when(restTemplate.getForObject("/latest?base=IDR", FrankfurterLatestResponse.class))
                .thenReturn(mockResponse);

        // Act
        List<Object> result = fetcher.fetchData();

        // Assert
        assertFalse(result.isEmpty());
        Map<String, Object> data = (Map<String, Object>) result.get(0);
        
        double rateUsd = 0.000064235;
        double expectedBuySpread = (1.0 / rateUsd) * (1.0 + 0.00142);
        
        assertEquals(expectedBuySpread, (Double) data.get("USD_BuySpread_IDR"), 0.000001);
    }
}

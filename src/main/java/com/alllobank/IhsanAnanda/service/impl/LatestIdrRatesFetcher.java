package com.alllobank.IhsanAnanda.service.impl;

import com.alllobank.IhsanAnanda.dto.FrankfurterLatestResponse;
import com.alllobank.IhsanAnanda.service.IDRDataFetcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class LatestIdrRatesFetcher implements IDRDataFetcher {

    private final RestTemplate restTemplate;

    @Value("${spring.idr.spread-factor}")
    private double spreadFactor;

    @Override
    public List<Object> fetchData() {
        FrankfurterLatestResponse response = restTemplate.getForObject("/latest?base=IDR", FrankfurterLatestResponse.class);
        List<Object> resultList = new ArrayList<>();
        log.info("Latest resp : " + response.toString());
        if (response != null && response.getRates() != null) {
            Map<String, Object> dataMap = new LinkedHashMap<>();
            dataMap.put("date", response.getDate());
            dataMap.put("base", response.getBase());
            
            Map<String, Double> rates = response.getRates();
            Double rateUsd = rates.get("USD");
            
            if (rateUsd != null) {
                double usdBuySpreadIdr = (1.0 / rateUsd) * (1.0 + spreadFactor);
                dataMap.put("USD_BuySpread_IDR", usdBuySpreadIdr);
            }
            
            dataMap.put("rates", rates);
            resultList.add(dataMap);
        }
        
        return resultList;
    }

    @Override
    public String getResourceType() {
        return "latest_idr_rates";
    }
}

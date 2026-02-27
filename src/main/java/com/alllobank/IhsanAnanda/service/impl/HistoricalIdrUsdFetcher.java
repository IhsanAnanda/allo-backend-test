package com.alllobank.IhsanAnanda.service.impl;

import com.alllobank.IhsanAnanda.dto.FrankfurterHistoricalResponse;
import com.alllobank.IhsanAnanda.service.IDRDataFetcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class HistoricalIdrUsdFetcher implements IDRDataFetcher {

    private final RestTemplate restTemplate;

    @Override
    public List<Object> fetchData() {
        FrankfurterHistoricalResponse response = restTemplate.getForObject(
                "/2024-01-01..2024-01-05?from=IDR&to=USD", FrankfurterHistoricalResponse.class);
        List<Object> resultList = new ArrayList<>();
        log.info("Historical resp : " + response.toString());
        if (response != null) {
            resultList.add(response);
        }
        return resultList;
    }

    @Override
    public String getResourceType() {
        return "historical_idr_usd";
    }
}

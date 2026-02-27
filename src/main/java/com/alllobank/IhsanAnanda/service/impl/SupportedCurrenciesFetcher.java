package com.alllobank.IhsanAnanda.service.impl;

import com.alllobank.IhsanAnanda.service.IDRDataFetcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupportedCurrenciesFetcher implements IDRDataFetcher {

    private final RestTemplate restTemplate;

    @Override
    public List<Object> fetchData() {
        @SuppressWarnings("unchecked")
        Map<String, String> response = restTemplate.getForObject("/currencies", Map.class);
        List<Object> resultList = new ArrayList<>();
        log.info("Currency resp : " + response.toString());
        if (response != null) {
            resultList.add(response);
        }
        return resultList;
    }

    @Override
    public String getResourceType() {
        return "supported_currencies";
    }
}

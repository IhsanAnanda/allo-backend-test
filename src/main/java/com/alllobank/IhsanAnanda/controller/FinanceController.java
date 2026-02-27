package com.alllobank.IhsanAnanda.controller;

import com.alllobank.IhsanAnanda.service.FinancialDataStore;
import com.alllobank.IhsanAnanda.service.IDRDataFetcher;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.annotation.PostConstruct;

@RestController
@RequestMapping("/api/finance")
@RequiredArgsConstructor
public class FinanceController {

    private final FinancialDataStore dataStore;
    private final List<IDRDataFetcher> fetcherList;
    private Map<String, IDRDataFetcher> strategyMap;

    @PostConstruct
    public void init() {
        // Map based lookup constructed from injected fetchers
        strategyMap = fetcherList.stream()
                .collect(Collectors.toMap(IDRDataFetcher::getResourceType, fetcher -> fetcher));
    }

    @GetMapping("/data/{resourceType}")
    public ResponseEntity<List<Object>> getFinanceData(@PathVariable String resourceType) {
        if (!strategyMap.containsKey(resourceType)) {
            return ResponseEntity.notFound().build();
        }
        
        List<Object> data = dataStore.getData(resourceType);
        return ResponseEntity.ok(data);
    }
}

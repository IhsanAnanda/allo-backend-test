package com.alllobank.IhsanAnanda.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements ApplicationRunner {

    private final List<IDRDataFetcher> fetchers;
    private final FinancialDataStore dataStore;

    @Override
    public void run(ApplicationArguments args) {
        log.info("Starting initial data ingestion from Frankfurter API...");
        
        for (IDRDataFetcher fetcher : fetchers) {
            try {
                log.info("Fetching data for resource type: {}", fetcher.getResourceType());
                List<Object> data = fetcher.fetchData();
                dataStore.storeData(fetcher.getResourceType(), data);
            } catch (Exception e) {
                log.error("Failed to fetch data for {}: {}", fetcher.getResourceType(), e.getMessage());
                // In a real prod app, you might want to retry or fail startup
            }
        }
        
        dataStore.setInitialized();
        log.info("Data ingestion complete. Store is now immutable.");
    }
}

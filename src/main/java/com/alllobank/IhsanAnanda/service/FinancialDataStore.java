package com.alllobank.IhsanAnanda.service;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FinancialDataStore {

    private Map<String, List<Object>> dataStore = new ConcurrentHashMap<>();
    private boolean initialized = false;

    public void storeData(String resourceType, List<Object> data) {
        if (initialized) {
            throw new IllegalStateException("Data store is already initialized and immutable.");
        }
        dataStore.put(resourceType, data);
    }

    public void setInitialized() {
        this.initialized = true;
        // Optionally make it structurally immutable
        dataStore = Collections.unmodifiableMap(new HashMap<>(dataStore));
    }

    public List<Object> getData(String resourceType) {
        return dataStore.getOrDefault(resourceType, Collections.emptyList());
    }
}

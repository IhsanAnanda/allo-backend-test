package com.alllobank.IhsanAnanda.service;

import com.alllobank.IhsanAnanda.service.impl.LatestIdrRatesFetcher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class FinancialDataStoreIntegrationTest {

    @Autowired
    private FinancialDataStore dataStore;

    @MockBean
    private LatestIdrRatesFetcher latestFetcher;

    @Test
    void testDataIsLoadedOnStartup() {
        assertNotNull(dataStore);
        // The store should be initialized by the time this test runs because ApplicationRunner executed.
        assertThrows(IllegalStateException.class, () -> dataStore.storeData("test", Collections.emptyList()));
    }
}

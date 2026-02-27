package com.alllobank.IhsanAnanda.dto;

import lombok.Data;
import java.util.Map;

@Data
public class FrankfurterLatestResponse {
    private Double amount;
    private String base;
    private String date;
    private Map<String, Double> rates;
}

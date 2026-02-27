package com.alllobank.IhsanAnanda.dto;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class FinanceDataDTO {
    private String resourceType;
    private Object data;
}

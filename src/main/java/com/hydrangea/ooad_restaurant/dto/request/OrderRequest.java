package com.hydrangea.ooad_restaurant.dto.request;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class OrderRequest {
    private Long restaurantId;
    private LocalDateTime orderTime;
    private Map<String, Integer> itemQuantities;
}

package com.hydrangea.ooad_restaurant.dto.response;

import java.time.LocalDateTime;

import com.hydrangea.ooad_restaurant.constant.PaymentStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {
    private Long id;
    private LocalDateTime paymentTime;
    private PaymentStatus status;
}

package com.hydrangea.ooad_restaurant.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.hydrangea.ooad_restaurant.constant.OrderStatus;
import com.hydrangea.ooad_restaurant.dto.request.OrderRequest;
import com.hydrangea.ooad_restaurant.dto.request.PaymentRequest;
import com.hydrangea.ooad_restaurant.dto.response.OrderResponse;

import com.hydrangea.ooad_restaurant.entity.Order;
import com.hydrangea.ooad_restaurant.mapper.OrderMapper;
import lombok.RequiredArgsConstructor;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderMapper orderMapper;
    private final RestaurantService restaurantService;
    private final PaymentService paymentService;

    public OrderResponse createOrder(OrderRequest orderRequest) {
        Order order = new Order();
        
        if (!isOpen(orderRequest.getRestaurantId(), orderRequest.getOrderTime())) {
            throw new IllegalArgumentException("Restaurant is closed");
        }

        order.setOrderId(new randomUUID().toString());
        order.setOrderTime(orderRequest.getOrderTime());
        order.setStatus(OrderStatus.PROCESSING);
        order.setTotalPrice(orderRequest.getTotalPrice());
        order.setPaymentMethod(orderRequest.getPaymentMethod());
        order.setRestaurant(restaurantService.getRestaurant(orderRequest.getRestaurantId()));

        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setOrderId(orderRequest.getOrderId());
        paymentService.createPayment(paymentRequest);
        

        return orderMapper.toOrderResponse(order);
    }

    // Helper method to check if the restaurant is open at the given time
    private boolean isOpen(Long id, LocalDateTime time) {
        return restaurantService.checkStatus(id, time);
    }
}

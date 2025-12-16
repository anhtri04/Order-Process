package com.hydrangea.ooad_restaurant.mapper;

import com.hydrangea.ooad_restaurant.dto.request.OrderRequest;
import com.hydrangea.ooad_restaurant.dto.response.OrderResponse;
import com.hydrangea.ooad_restaurant.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderResponse toOrderResponse(Order order);
    Order toOrder(OrderRequest orderRequest);
}

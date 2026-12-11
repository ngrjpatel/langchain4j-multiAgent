package com.ecommerce.order_service.service;

import com.ecommerce.order_service.model.OrderModel;

import java.util.List;

public interface OrderService {
    OrderModel createOrder(OrderModel orderModel);
    OrderModel getOrderById(Long orderId);
    List<OrderModel> getOrdersByUserId(Long userId);
}

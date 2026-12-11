package com.ecommerce.order_service.service;

import com.ecommerce.order_service.entity.OrderEntity;
import com.ecommerce.order_service.model.OrderModel;
import com.ecommerce.order_service.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public OrderModel createOrder(OrderModel orderModel) {
        OrderEntity entity = mapToEntity(orderModel);
        OrderEntity savedEntity = orderRepository.save(entity);
        return mapToModel(savedEntity);
    }

    @Override
    public OrderModel getOrderById(Long orderId) {
        OrderEntity entity = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found with id: " + orderId));
        return mapToModel(entity);
    }

    @Override
    public List<OrderModel> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::mapToModel)
                .toList();
    }

    private OrderEntity mapToEntity(OrderModel orderModel) {
        OrderEntity entity = new OrderEntity();
        entity.setOrderId(orderModel.getOrderId());
        entity.setUserId(orderModel.getUserId());
        entity.setProductId(orderModel.getProductId());
        entity.setQuantity(orderModel.getQuantity());
        entity.setTotalAmount(orderModel.getTotalAmount());
        entity.setStatus(orderModel.getStatus());
        return entity;
    }

    private OrderModel mapToModel(OrderEntity orderEntity) {
        return new OrderModel(
                orderEntity.getOrderId(),
                orderEntity.getUserId(),
                orderEntity.getProductId(),
                orderEntity.getQuantity(),
                orderEntity.getTotalAmount(),
                orderEntity.getStatus()
        );
    }
}

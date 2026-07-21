package com.restaurant.OrderItem;

import com.restaurant.OrderItem.DTO.OrderItemRequestDTO;
import com.restaurant.OrderItem.DTO.OrderItemResponseDTO;

import java.util.List;

public interface OrderItemService {

    List<OrderItemResponseDTO> getAllOrderItems();

    OrderItemResponseDTO getOrderItemById(Long id);

    OrderItemResponseDTO createOrderItem(OrderItemRequestDTO request);

    OrderItemResponseDTO updateOrderItem(Long id, OrderItemRequestDTO request);

    void deleteOrderItem(Long id);

}
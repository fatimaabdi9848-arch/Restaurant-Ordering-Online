package com.restaurant.OrderItem;

import com.restaurant.Exception.ResourceNotFoundException;
import com.restaurant.MenuItem.MenuItem;
import com.restaurant.MenuItem.MenuItemRepository;
import com.restaurant.Order.Order;
import com.restaurant.Order.OrderRepository;
import com.restaurant.OrderItem.DTO.OrderItemRequestDTO;
import com.restaurant.OrderItem.DTO.OrderItemResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemServiceImpl implements OrderItemService {


    private final OrderItemRepository orderItemRepository;

    private final OrderRepository orderRepository;

    private final MenuItemRepository menuItemRepository;



    @Override
    public List<OrderItemResponseDTO> getAllOrderItems() {

        return orderItemRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }



    @Override
    public OrderItemResponseDTO getOrderItemById(Long id) {


        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order item not found"));


        return mapToResponse(orderItem);

    }




    @Override
    public OrderItemResponseDTO createOrderItem(OrderItemRequestDTO request) {


        Order order = orderRepository.findById(request.getOrderID())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));



        MenuItem menuItem = menuItemRepository.findById(request.getMenuItemID())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Menu item not found"));



        OrderItem orderItem = new OrderItem();

        orderItem.setOrder(order);
        orderItem.setMenuItem(menuItem);
        orderItem.setQuantity(request.getQuantity());
        orderItem.setUnitPrice(request.getUnitPrice());
        orderItem.setSubTotal(request.getSubTotal());


        return mapToResponse(
                orderItemRepository.save(orderItem)
        );

    }





    @Override
    public OrderItemResponseDTO updateOrderItem(Long id, OrderItemRequestDTO request) {


        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order item not found"));



        orderItem.setQuantity(request.getQuantity());
        orderItem.setUnitPrice(request.getUnitPrice());
        orderItem.setSubTotal(request.getSubTotal());


        return mapToResponse(
                orderItemRepository.save(orderItem)
        );

    }





    @Override
    public void deleteOrderItem(Long id) {


        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order item not found"));


        orderItemRepository.delete(orderItem);

    }





    private OrderItemResponseDTO mapToResponse(OrderItem orderItem){


        OrderItemResponseDTO response = new OrderItemResponseDTO();


        response.setOrderItemID(orderItem.getOrderItemID());

        response.setOrderID(
                orderItem.getOrder().getOrderID()
        );

        response.setMenuItemID(
                orderItem.getMenuItem().getMenuItemID()
        );

        response.setQuantity(orderItem.getQuantity());

        response.setUnitPrice(orderItem.getUnitPrice());

        response.setSubTotal(orderItem.getSubTotal());


        return response;

    }

}
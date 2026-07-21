package com.restaurant.Order;

import com.restaurant.Exception.ResourceNotFoundException;
import com.restaurant.Order.DTO.OrderRequestDTO;
import com.restaurant.Order.DTO.OrderResponseDTO;
import com.restaurant.User.User;
import com.restaurant.User.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {


    private final OrderRepository orderRepository;

    private final UserRepository userRepository;



    @Override
    public List<OrderResponseDTO> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }



    @Override
    public OrderResponseDTO getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        return mapToResponse(order);

    }



    @Override
    public OrderResponseDTO createOrder(OrderRequestDTO request) {


        User user = userRepository.findById(request.getUserID())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));


        Order order = new Order();

        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus(request.getStatus());


        return mapToResponse(
                orderRepository.save(order)
        );

    }




    @Override
    public OrderResponseDTO updateOrder(Long id, OrderRequestDTO request) {


        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));


        order.setTotalAmount(request.getTotalAmount());
        order.setStatus(request.getStatus());


        return mapToResponse(
                orderRepository.save(order)
        );

    }




    @Override
    public void deleteOrder(Long id) {


        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));


        orderRepository.delete(order);

    }




    private OrderResponseDTO mapToResponse(Order order){


        OrderResponseDTO response = new OrderResponseDTO();


        response.setOrderID(order.getOrderID());
        response.setUserID(order.getUser().getUserID());
        response.setOrderDate(order.getOrderDate());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());


        return response;

    }

}
package com.restaurant.Order;

import com.restaurant.Order.DTO.OrderRequestDTO;
import com.restaurant.Order.DTO.OrderResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders(){

        return ResponseEntity.ok(
                orderService.getAllOrders()
        );

    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                orderService.getOrderById(id)
        );

    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(
            @Valid @RequestBody OrderRequestDTO request){


        return new ResponseEntity<>(
                orderService.createOrder(request),
                HttpStatus.CREATED
        );

    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> updateOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequestDTO request){


        return ResponseEntity.ok(
                orderService.updateOrder(id, request)
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable Long id){


        orderService.deleteOrder(id);


        return ResponseEntity.ok(
                "Order deleted successfully"
        );

    }

}
package com.restaurant.OrderItem;

import com.restaurant.OrderItem.DTO.OrderItemRequestDTO;
import com.restaurant.OrderItem.DTO.OrderItemResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
@RequiredArgsConstructor
public class OrderItemController {

    private final OrderItemService orderItemService;

    @GetMapping
    public ResponseEntity<List<OrderItemResponseDTO>> getAllOrderItems(){

        return ResponseEntity.ok(
                orderItemService.getAllOrderItems()
        );

    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItemResponseDTO> getOrderItemById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                orderItemService.getOrderItemById(id)
        );

    }

    @PostMapping
    public ResponseEntity<OrderItemResponseDTO> createOrderItem(
            @Valid @RequestBody OrderItemRequestDTO request){


        return new ResponseEntity<>(
                orderItemService.createOrderItem(request),
                HttpStatus.CREATED
        );

    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItemResponseDTO> updateOrderItem(
            @PathVariable Long id,
            @Valid @RequestBody OrderItemRequestDTO request){


        return ResponseEntity.ok(
                orderItemService.updateOrderItem(id, request)
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrderItem(
            @PathVariable Long id){


        orderItemService.deleteOrderItem(id);


        return ResponseEntity.ok(
                "Order item deleted successfully"
        );

    }

}
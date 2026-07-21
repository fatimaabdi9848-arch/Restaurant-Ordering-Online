package com.restaurant.OrderItem.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemRequestDTO {

    @NotNull(message = "Order ID is required")
    private Long orderID;


    @NotNull(message = "Menu Item ID is required")
    private Long menuItemID;


    @NotNull(message = "Quantity is required")
    private Integer quantity;


    private BigDecimal unitPrice;


    private BigDecimal subTotal;

}
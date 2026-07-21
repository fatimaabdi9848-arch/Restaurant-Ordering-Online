package com.restaurant.OrderItem.DTO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemResponseDTO {

    private Long orderItemID;

    private Long orderID;

    private Long menuItemID;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal subTotal;

}
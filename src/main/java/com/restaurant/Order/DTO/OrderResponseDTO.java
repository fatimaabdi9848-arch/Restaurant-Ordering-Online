package com.restaurant.Order.DTO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class OrderResponseDTO {

    private Long orderID;

    private Long userID;

    private LocalDateTime orderDate;

    private BigDecimal totalAmount;

    private String status;

}
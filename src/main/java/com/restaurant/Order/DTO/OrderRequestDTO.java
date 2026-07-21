package com.restaurant.Order.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderRequestDTO {

    @NotNull(message = "User ID is required")
    private Long userID;


    private BigDecimal totalAmount;


    private String status;

}
package com.restaurant.MenuItem.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class MenuItemRequestDTO {

    @NotNull(message = "Category ID is required")
    private Long categoryID;


    @NotBlank(message = "Item name is required")
    private String itemName;


    private String description;


    @NotNull(message = "Price is required")
    private BigDecimal price;


    private String imageURL;


    private Boolean isAvailable;

}

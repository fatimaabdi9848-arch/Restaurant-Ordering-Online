package com.restaurant.MenuItem.DTO;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class MenuItemResponseDTO {

    private Long menuItemID;

    private String itemName;

    private String description;

    private BigDecimal price;

    private String imageURL;

    private Boolean isAvailable;

    private String categoryName;

}
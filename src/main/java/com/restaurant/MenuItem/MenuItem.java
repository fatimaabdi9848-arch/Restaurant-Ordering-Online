package com.restaurant.MenuItem;

import com.restaurant.Category.Category;
import com.restaurant.OrderItem.OrderItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "MenuItems")
@Getter
@Setter
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long menuItemID;


    @ManyToOne
    @JoinColumn(name = "categoryID", nullable = false)
    private Category category;


    @Column(nullable = false, length = 100)
    private String itemName;


    @Column(length = 255)
    private String description;


    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;


    @Column(length = 255)
    private String imageURL;


    private Boolean isAvailable;


    @OneToMany(mappedBy = "menuItem",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<OrderItem> orderItems;

}
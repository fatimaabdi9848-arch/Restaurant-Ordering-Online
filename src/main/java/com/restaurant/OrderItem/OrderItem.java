package com.restaurant.OrderItem;

import com.restaurant.MenuItem.MenuItem;
import com.restaurant.Order.Order;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "OrderItems")
@Getter
@Setter
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemID;


    @ManyToOne
    @JoinColumn(name = "orderID", nullable = false)
    private Order order;


    @ManyToOne
    @JoinColumn(name = "menuItemID", nullable = false)
    private MenuItem menuItem;


    @Column(nullable = false)
    private Integer quantity;


    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;


    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subTotal;

}
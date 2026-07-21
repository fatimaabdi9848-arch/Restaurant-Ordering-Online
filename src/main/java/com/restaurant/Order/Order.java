package com.restaurant.Order;

import com.restaurant.OrderItem.OrderItem;
import com.restaurant.User.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Orders")
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderID;


    @ManyToOne
    @JoinColumn(name = "userID", nullable = false)
    private User user;


    @Column(nullable = false)
    private LocalDateTime orderDate;


    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;


    @Column(length = 30)
    private String status;


    @OneToMany(mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<OrderItem> orderItems;

}
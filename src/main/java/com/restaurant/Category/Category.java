package com.restaurant.Category;

import com.restaurant.MenuItem.MenuItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Categories")
@Getter
@Setter
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryID;


    @Column(nullable = false, length = 100)
    private String categoryName;


    @Column(length = 255)
    private String description;


    @OneToMany(mappedBy = "category",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<MenuItem> menuItems;

}
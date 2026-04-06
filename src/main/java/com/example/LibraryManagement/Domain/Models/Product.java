package com.example.LibraryManagement.Domain.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int product_Id;
    private String name;
    private String Description;
    private double price;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Product product;
    private LocalDateTime CreatedAt;
    private boolean DeletedAt;
}

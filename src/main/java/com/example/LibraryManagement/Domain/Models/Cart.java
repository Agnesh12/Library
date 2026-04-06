package com.example.LibraryManagement.Domain.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String Name;
    private String Description;
    @OneToMany(mappedBy = "product")
    List<Product> products;
    private boolean DeletedAt;
}

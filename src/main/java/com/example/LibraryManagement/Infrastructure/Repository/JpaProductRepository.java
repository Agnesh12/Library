package com.example.LibraryManagement.Infrastructure.Repository;

import com.example.LibraryManagement.Domain.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaProductRepository extends JpaRepository<Product,Integer> {
}

package com.example.LibraryManagement.Infrastructure.Repository;

import com.example.LibraryManagement.Domain.Models.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaCartRepository extends JpaRepository<Cart, Integer> {
}

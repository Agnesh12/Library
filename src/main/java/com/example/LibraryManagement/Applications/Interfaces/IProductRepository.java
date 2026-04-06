package com.example.LibraryManagement.Applications.Interfaces;

import com.example.LibraryManagement.Domain.Models.Product;

import java.util.List;

public interface IProductRepository {
    public List<Product> GetAllProducts();
}

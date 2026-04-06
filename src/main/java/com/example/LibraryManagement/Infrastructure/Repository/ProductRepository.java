package com.example.LibraryManagement.Infrastructure.Repository;

import com.example.LibraryManagement.Applications.Interfaces.IProductRepository;
import com.example.LibraryManagement.Domain.Models.Product;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class ProductRepository implements IProductRepository {
    private JpaProductRepository _productRepo;

    public ProductRepository(JpaProductRepository productRepo) {
        this._productRepo = productRepo;
    }
    public List<Product> GetAllProducts() {
        return _productRepo.findAll();
    }
}

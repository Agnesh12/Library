package com.example.LibraryManagement.Applications.Interfaces;
import com.example.LibraryManagement.Applications.DTO.ProductResponseDto;


import java.util.List;

public interface IProductService {
    public List<ProductResponseDto> GetAllProducts();
}

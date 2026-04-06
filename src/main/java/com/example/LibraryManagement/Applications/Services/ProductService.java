package com.example.LibraryManagement.Applications.Services;

import com.example.LibraryManagement.Applications.DTO.ProductResponseDto;
import com.example.LibraryManagement.Applications.Interfaces.IProductRepository;
import com.example.LibraryManagement.Applications.Interfaces.IProductService;
import com.example.LibraryManagement.Applications.MapperService.MapStructMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService implements IProductService {
    private IProductRepository _productRepository;
    private MapStructMapper mapStructMapper;
    @Autowired
    public ProductService(IProductRepository productRepository,MapStructMapper mapStructMapper) {
        this._productRepository = productRepository;
        this.mapStructMapper = mapStructMapper;
    }
    public List<ProductResponseDto> GetAllProducts() {
        return mapStructMapper.ProductToProductResponseDto(_productRepository.GetAllProducts());
    }
}

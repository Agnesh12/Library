package com.example.LibraryManagement.API.Controllers;

import com.example.LibraryManagement.API.Response.ApiResponse;
import com.example.LibraryManagement.Applications.DTO.ProductResponseDto;
import com.example.LibraryManagement.Applications.Interfaces.IProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@RestController
@RequestMapping(value = "api/v1/")
public class ProductController {

    private IProductService _productService;
    @Autowired
    public ProductController(IProductService productService) {
        this._productService = productService;
    }
    
    @GetMapping("get/All/Products")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> GetALlProduct() {
        List<ProductResponseDto> result = _productService.GetAllProducts();
        if(result.isEmpty()) {
            log.info("No Records Found");
            return ResponseEntity.status(404).body(new ApiResponse<>(result, "No products found", false));
        }
        log.info("All Products Records");
        return ResponseEntity.ok(new ApiResponse<>(result,"ALl Product Records", true));
    }
}

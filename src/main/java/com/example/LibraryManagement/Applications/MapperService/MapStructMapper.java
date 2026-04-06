package com.example.LibraryManagement.Applications.MapperService;

import com.example.LibraryManagement.Applications.DTO.ProductResponseDto;
import com.example.LibraryManagement.Domain.Models.Product;
import org.mapstruct.Mapper;


import java.util.List;

@Mapper(componentModel = "spring")
public interface MapStructMapper {
    List<ProductResponseDto> ProductToProductResponseDto(List<Product> product);
}

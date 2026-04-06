package com.example.LibraryManagement.API.Controllers;

import com.example.LibraryManagement.API.Response.ApiResponse;
import com.example.LibraryManagement.Applications.Interfaces.ICartRepository;
import com.example.LibraryManagement.Applications.Interfaces.ICartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
@Slf4j
public class CartController {
    private ICartService _cartService;
    @Autowired
    public CartController(ICartService cartService) {
        this._cartService = cartService;
    }

    @GetMapping("get/cart")
    public ResponseEntity<ApiResponse<CartResponseDto>> getCart() {

    }
}

package com.example.product_service.controller;

import com.example.product_service.dto.ProductResponseDTO;
import com.example.product_service.entity.ProductEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @GetMapping("/{id}")
    public ProductResponseDTO getProductById(@PathVariable Long id) {
        // 1. Giả lập dữ liệu ProductEntity đầy đủ lấy từ Database
        ProductEntity productEntity = new ProductEntity(
                id,
                "Laptop Gaming ROG Strix",
                "SKU-INTERNAL-9988",
                22000000.0, // Giá nhập (nhạy cảm)
                28500000.0, // Giá bán
                15          // Tồn kho (nhạy cảm)
        );

        // 2. Map dữ liệu sang ProductResponseDTO để ẩn thông tin nhạy cảm
        ProductResponseDTO responseDTO = new ProductResponseDTO();
        responseDTO.setId(productEntity.getId());
        responseDTO.setName(productEntity.getName());
        responseDTO.setSellPrice(productEntity.getSellPrice());

        return responseDTO;
    }
}
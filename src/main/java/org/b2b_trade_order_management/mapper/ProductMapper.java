package org.b2b_trade_order_management.mapper;

import org.b2b_trade_order_management.dto.product.ProductRequestDto;
import org.b2b_trade_order_management.dto.product.ProductResponseDto;
import org.b2b_trade_order_management.entity.Product;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ProductMapper {
    public static Product toEntity(ProductRequestDto dto) {
        Product product = new Product();
        product.setProductCode(dto.getProductCode());
        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setUnit(dto.getUnit());
        product.setBasePrice(dto.getBasePrice());
        product.setDescription(dto.getDescription());
        product.setCreatedAt(LocalDateTime.now());
        return product;
    }

    public static ProductResponseDto toDto(Product product) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(product.getId());
        dto.setProductCode(product.getProductCode());
        dto.setProductName(product.getProductName());
        dto.setCategory(product.getCategory());
        dto.setUnit(product.getUnit());
        dto.setBasePrice(product.getBasePrice());
        dto.setActive(product.isActive());
        dto.setCreatedAt(product.getCreatedAt());
        return dto;
    }
}

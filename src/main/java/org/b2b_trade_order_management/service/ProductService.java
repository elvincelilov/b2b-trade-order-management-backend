package org.b2b_trade_order_management.service;

import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.product.ProductRequestDto;
import org.b2b_trade_order_management.dto.product.ProductResponseDto;
import org.b2b_trade_order_management.entity.Product;
import org.b2b_trade_order_management.mapper.ProductMapper;
import org.b2b_trade_order_management.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponseDto create(ProductRequestDto dto) {

        if (productRepository.existsByProductCode(dto.getProductCode())) {
            throw new RuntimeException("Product code already exists");
        }

        Product product = ProductMapper.toEntity(dto);

        productRepository.save(product);

        return ProductMapper.toDto(product);
    }

    public Page<ProductResponseDto> getAll(String search, Pageable pageable) {

        Page<Product> products;

        if (search != null && !search.isEmpty()) {
            products = productRepository
                    .findByDeletedFalseAndProductNameContainingIgnoreCase(search, pageable);
        } else {
            products = productRepository
                    .findByDeletedFalseAndActiveTrue(pageable);
        }

        return products.map(ProductMapper::toDto);
    }

    public Page<ProductResponseDto> getInactive(Pageable pageable){
        return productRepository
                .findByDeletedFalseAndActiveFalse(pageable)
                .map(ProductMapper::toDto);
    }

    public ProductResponseDto update(Long id, ProductRequestDto dto) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setProductName(dto.getProductName());
        product.setCategory(dto.getCategory());
        product.setUnit(dto.getUnit());
        product.setBasePrice(dto.getBasePrice());
        product.setDescription(dto.getDescription());
        product.setUpdatedAt(LocalDateTime.now());

        productRepository.save(product);

        return ProductMapper.toDto(product);
    }

    public void deactivate(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setActive(false);
        productRepository.save(product);
    }

    public void activate(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setActive(true);
        productRepository.save(product);
    }
}

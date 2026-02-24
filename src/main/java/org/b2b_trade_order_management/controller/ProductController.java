package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.product.ProductRequestDto;
import org.b2b_trade_order_management.dto.product.ProductResponseDto;
import org.b2b_trade_order_management.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
@Tag(name = "B2B Product Management",
        description = "Product catalog management within the B2B trade platform")
public class ProductController {

    private final ProductService productService;

    @Operation(summary = "List active products",
            description = "Returns paginated list of active products with optional search")
    @ApiResponse(responseCode = "200", description = "Products fetched successfully")
    @PreAuthorize("hasAnyRole('BUYER','SELLER','ADMIN')")
    @GetMapping
    public Page<ProductResponseDto> list(
            @Parameter(description = "Search by product name")
            @RequestParam(required = false) String search,
            Pageable pageable) {

        return productService.getAll(search, pageable);
    }

    @Operation(summary = "List inactive products",
            description = "Returns paginated list of inactive products (ADMIN only)")
    @ApiResponse(responseCode = "200", description = "Inactive products fetched successfully")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/inactive")
    public Page<ProductResponseDto> inactive(Pageable pageable) {
        return productService.getInactive(pageable);
    }

    @Operation(summary = "Create product",
            description = "Creates a new product in the B2B catalog (ADMIN only)")
    @ApiResponse(responseCode = "200", description = "Product created successfully")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ProductResponseDto create(
            @RequestBody ProductRequestDto dto) {
        return productService.create(dto);
    }

    @Operation(summary = "Update product",
            description = "Updates product details (ADMIN only)")
    @ApiResponse(responseCode = "200", description = "Product updated successfully")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ProductResponseDto update(
            @Parameter(description = "Product ID", example = "1")
            @PathVariable Long id,
            @RequestBody ProductRequestDto dto) {

        return productService.update(id, dto);
    }

    @Operation(summary = "Deactivate product",
            description = "Marks product as inactive (ADMIN only)")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/deactivate")
    public void deactivate(
            @Parameter(description = "Product ID", example = "1")
            @PathVariable Long id) {

        productService.deactivate(id);
    }

    @Operation(summary = "Activate product",
            description = "Reactivates product (ADMIN only)")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/activate")
    public void activate(
            @Parameter(description = "Product ID", example = "1")
            @PathVariable Long id) {

        productService.activate(id);
    }
}

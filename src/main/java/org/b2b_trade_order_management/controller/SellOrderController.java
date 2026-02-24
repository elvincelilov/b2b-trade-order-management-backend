package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.sell_order.SellOrderRequestDto;
import org.b2b_trade_order_management.dto.sell_order.SellOrderResponseDto;
import org.b2b_trade_order_management.entity.OrderStatus;
import org.b2b_trade_order_management.service.SellOrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sell-orders")
@RequiredArgsConstructor
@PreAuthorize("hasRole('SELLER')")
@Tag(name = "B2B Seller - Orders",
        description = "Operations for sellers to manage their sell orders")
public class SellOrderController {

    private final SellOrderService service;

    @Operation(
            summary = "Create sell order",
            description = "Creates a new sell order by authenticated seller"
    )
    @ApiResponse(responseCode = "200", description = "Sell order created successfully")
    @PostMapping
    public ResponseEntity<SellOrderResponseDto> create(
            @RequestBody SellOrderRequestDto dto,
            Authentication authentication) {

        return ResponseEntity.ok(
                service.create(dto, authentication.getName())
        );
    }

    @Operation(
            summary = "Get my sell orders",
            description = "Returns paginated list of seller's orders with optional status filtering"
    )
    @ApiResponse(responseCode = "200", description = "Sell orders fetched successfully")
    @GetMapping
    public ResponseEntity<Page<SellOrderResponseDto>> getMyOrders(

            @Parameter(description = "Filter by order status", example = "OPEN")
            @RequestParam(required = false) OrderStatus status,

            Authentication authentication,
            Pageable pageable) {

        return ResponseEntity.ok(
                service.getMyOrders(authentication.getName(), status, pageable)
        );
    }

    @Operation(
            summary = "Cancel sell order",
            description = "Cancels seller's own order"
    )
    @ApiResponse(responseCode = "204", description = "Order cancelled successfully")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(
            @Parameter(description = "Order ID", example = "1")
            @PathVariable Long id,
            Authentication authentication) {

        service.cancel(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}

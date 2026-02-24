package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.buy_order.BuyOrderRequestDto;
import org.b2b_trade_order_management.dto.buy_order.BuyOrderResponseDto;
import org.b2b_trade_order_management.entity.OrderStatus;
import org.b2b_trade_order_management.service.BuyOrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/buy-orders")
@RequiredArgsConstructor
@PreAuthorize("hasRole('BUYER')")
@Tag(name = "B2B Buyer - Orders",
        description = "Operations for buyers to manage their purchase orders")
public class BuyOrderController {

    private final BuyOrderService service;

    @Operation(summary = "Create buy order",
            description = "Creates a new purchase order by authenticated buyer")
    @ApiResponse(responseCode = "200", description = "Buy order created successfully")
    @PostMapping
    public ResponseEntity<BuyOrderResponseDto> create(
            @RequestBody BuyOrderRequestDto dto,
            Authentication authentication) {

        return ResponseEntity.ok(service.create(dto, authentication.getName()));
    }

    @Operation(summary = "Get my buy orders",
            description = "Returns paginated list of buyer's orders with optional status filtering")
    @ApiResponse(responseCode = "200", description = "Orders fetched successfully")
    @GetMapping
    public ResponseEntity<Page<BuyOrderResponseDto>> getMyOrders(

            @Parameter(description = "Filter by order status", example = "PENDING")
            @RequestParam(required = false) OrderStatus status,

            Authentication authentication,
            Pageable pageable) {

        return ResponseEntity.ok(
                service.getMyOrders(authentication.getName(), status, pageable)
        );
    }

    @Operation(summary = "Cancel buy order",
            description = "Cancels buyer's own order")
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

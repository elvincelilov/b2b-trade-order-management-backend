package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.order_book.OrderBookDto;
import org.b2b_trade_order_management.service.OrderBookService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/market")
@RequiredArgsConstructor
@Tag(name = "B2B Market - Order Book",
        description = "Market order book view for buyers and sellers")
public class OrderBookController {

    private final OrderBookService orderBookService;

    @Operation(
            summary = "Get order book by product",
            description = "Returns aggregated buy and sell orders for a specific product"
    )
    @ApiResponse(responseCode = "200", description = "Order book retrieved successfully")
    @PreAuthorize("hasAnyRole('BUYER','SELLER','ADMIN')")
    @GetMapping("/orderbook/{productId}")
    public ResponseEntity<OrderBookDto> getOrderBook(
            @Parameter(description = "Product ID", example = "1")
            @PathVariable Long productId) {

        return ResponseEntity.ok(orderBookService.getOrderBook(productId));
    }
}

package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.trade_transaction.MatchRequestDto;
import org.b2b_trade_order_management.dto.trade_transaction.TradeTransactionResponseDto;
import org.b2b_trade_order_management.service.TradeTransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/trades")
@Tag(name = "B2B Trade Matching",
        description = "Order matching and trade execution operations")
public class TradeController {

    private final TradeTransactionService tradeService;

    @Operation(
            summary = "Match buy and sell orders",
            description = "Executes order matching and creates trade transactions (ADMIN only)"
    )
    @ApiResponse(responseCode = "200", description = "Orders matched successfully")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/match")
    public ResponseEntity<TradeTransactionResponseDto> match(
            @RequestBody MatchRequestDto dto) {

        return ResponseEntity.ok(tradeService.matchOrders(dto));
    }
}

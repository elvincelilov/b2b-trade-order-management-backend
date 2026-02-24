package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.trade_transaction.AdminReportDto;
import org.b2b_trade_order_management.dto.trade_transaction.TradeTransactionResponseDto;
import org.b2b_trade_order_management.dto.user.UserReportDto;
import org.b2b_trade_order_management.service.ReportService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reports")
@Tag(name = "B2B Reporting & Analytics",
        description = "Platform-wide and user-specific trade reports")
public class ReportController {

    private final ReportService reportService;

    @Operation(
            summary = "Get platform summary report",
            description = "Returns overall trading statistics and analytics for ADMIN"
    )
    @ApiResponse(responseCode = "200", description = "Admin report generated successfully")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ResponseEntity<AdminReportDto> getAdminReport() {
        return ResponseEntity.ok(reportService.getAdminReport());
    }

    @Operation(
            summary = "Get platform trade history",
            description = "Returns paginated trade history across the entire B2B platform"
    )
    @ApiResponse(responseCode = "200", description = "Trade history fetched successfully")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/history")
    public ResponseEntity<Page<TradeTransactionResponseDto>> getAdminHistory(
            Pageable pageable) {

        return ResponseEntity.ok(reportService.getAdminHistory(pageable));
    }

    @Operation(
            summary = "Get personal trading summary",
            description = "Returns trading statistics for authenticated BUYER or SELLER"
    )
    @ApiResponse(responseCode = "200", description = "User report generated successfully")
    @PreAuthorize("hasAnyRole('BUYER','SELLER')")
    @GetMapping("/me")
    public ResponseEntity<UserReportDto> getMyReport(
            Authentication authentication) {

        return ResponseEntity.ok(
                reportService.getUserReport(authentication.getName())
        );
    }

    @Operation(
            summary = "Get personal trade history",
            description = "Returns paginated trade history for authenticated user"
    )
    @ApiResponse(responseCode = "200", description = "User trade history fetched successfully")
    @PreAuthorize("hasAnyRole('BUYER','SELLER')")
    @GetMapping("/me/history")
    public ResponseEntity<Page<TradeTransactionResponseDto>> getMyHistory(
            Authentication authentication,
            Pageable pageable) {

        return ResponseEntity.ok(
                reportService.getUserHistory(authentication.getName(), pageable)
        );
    }
}

package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.trade_transaction.AdminReportDto;
import org.b2b_trade_order_management.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/reports")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "B2B Admin - Platform Reports",
        description = "Administrative reporting and analytics for the B2B trade platform")
public class AdminReportController {

    private final ReportService reportService;

    @Operation(
            summary = "Get platform summary report",
            description = "Returns overall statistics including users, transactions and trade volume within the B2B platform"
    )
    @ApiResponse(responseCode = "200", description = "Report generated successfully")
    @GetMapping
    public ResponseEntity<AdminReportDto> getReport() {

        return ResponseEntity.ok(reportService.getAdminReport());
    }
}

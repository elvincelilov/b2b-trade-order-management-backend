package org.b2b_trade_order_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.user.UserResponseDto;
import org.b2b_trade_order_management.entity.Role;
import org.b2b_trade_order_management.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "B2B Admin - User Management",
        description = "Administrative operations for managing B2B platform users")
public class AdminController {

    private final UserService userService;

    @Operation(
            summary = "List platform users",
            description = "Returns paginated list of users registered in the B2B trade platform. Optional filtering by role."
    )
    @ApiResponse(responseCode = "200", description = "Users fetched successfully")
    @GetMapping
    public ResponseEntity<Page<UserResponseDto>> listUsers(

            @Parameter(description = "Filter users by role (e.g. ADMIN, BUYER, SUPPLIER)", example = "ADMIN")
            @RequestParam(required = false) Role role,

            Pageable pageable) {

        return ResponseEntity.ok(userService.getUsers(role, pageable));
    }

    @Operation(
            summary = "Block user account",
            description = "Blocks a user account and prevents access to the B2B platform"
    )
    @ApiResponse(responseCode = "200", description = "User blocked successfully")
    @PutMapping("/{id}/block")
    public ResponseEntity<String> block(
            @Parameter(description = "User ID", example = "1")
            @PathVariable Long id) {

        userService.blockUser(id);
        return ResponseEntity.ok("User blocked successfully");
    }

    @Operation(
            summary = "Unblock user account",
            description = "Restores access to a previously blocked user"
    )
    @ApiResponse(responseCode = "200", description = "User unblocked successfully")
    @PutMapping("/{id}/unblock")
    public ResponseEntity<String> unblock(
            @Parameter(description = "User ID", example = "1")
            @PathVariable Long id) {

        userService.unblockUser(id);
        return ResponseEntity.ok("User unblocked successfully");
    }

    @Operation(
            summary = "Delete user account",
            description = "Permanently deletes a user from the B2B trade platform"
    )
    @ApiResponse(responseCode = "200", description = "User deleted successfully")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @Parameter(description = "User ID", example = "1")
            @PathVariable Long id) {

        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}

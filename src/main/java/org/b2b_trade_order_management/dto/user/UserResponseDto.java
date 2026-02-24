package org.b2b_trade_order_management.dto.user;

import lombok.Data;
import org.b2b_trade_order_management.entity.Role;

import java.time.LocalDateTime;

@Data
public class UserResponseDto {
    private Long id;
    private String fullName;
    private String username;
    private String email;
    private String phone;
    private Role role;
    private boolean enabled;
    private boolean blocked;
    private LocalDateTime createdAt;
}

package org.b2b_trade_order_management.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.b2b_trade_order_management.entity.Role;

@Data
public class RegisterRequestDto {
    @NotBlank
    private String fullName;

    @NotBlank
    private String username;

    @Email
    private String email;

    @NotBlank
    private String phone;

    @Size(min = 6)
    private String password;

    private Role role;
}

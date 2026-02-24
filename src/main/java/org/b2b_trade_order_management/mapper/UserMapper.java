package org.b2b_trade_order_management.mapper;

import org.b2b_trade_order_management.dto.user.RegisterRequestDto;
import org.b2b_trade_order_management.dto.user.UserResponseDto;
import org.b2b_trade_order_management.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public static UserResponseDto toDto(User user) {

        UserResponseDto dto = new UserResponseDto();

        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        dto.setEnabled(user.isEnabled());
        dto.setCreatedAt(user.getCreatedAt());

        return dto;
    }

    public static User toEntity(RegisterRequestDto request) {

        User user = new User();

        user.setFullName(request.getFullName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        return user;
    }
}

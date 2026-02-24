package org.b2b_trade_order_management.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.user.RegisterRequestDto;
import org.b2b_trade_order_management.dto.user.UserResponseDto;
import org.b2b_trade_order_management.dto.login.LoginRequestDto;
import org.b2b_trade_order_management.dto.login.LoginResponseDto;
import org.b2b_trade_order_management.entity.Role;
import org.b2b_trade_order_management.entity.User;
import org.b2b_trade_order_management.exception.AlreadyExistsException;
import org.b2b_trade_order_management.exception.NotFoundException;
import org.b2b_trade_order_management.mapper.UserMapper;
import org.b2b_trade_order_management.repository.UserRepository;
import org.b2b_trade_order_management.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;

    @Transactional
    public UserResponseDto register(RegisterRequestDto dto) {

        if (dto.getRole() == Role.ADMIN) {
            throw new RuntimeException("Cannot register as ADMIN");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new AlreadyExistsException("Email already exists");
        }

        User user = userMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        user.setEnabled(true);
        userRepository.save(user);

        return UserMapper.toDto(user);
    }

    public LoginResponseDto login(LoginRequestDto dto) {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new NotFoundException("User not found"));

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getUsername(),
                        dto.getPassword()
                )
        );

        String token = jwtUtil.generateToken(user.getUsername());

        LoginResponseDto responseDto = new LoginResponseDto();
        responseDto.setToken(token);
        return responseDto;
    }
}

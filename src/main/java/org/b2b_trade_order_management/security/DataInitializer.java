package org.b2b_trade_order_management.security;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.entity.Role;
import org.b2b_trade_order_management.entity.User;
import org.b2b_trade_order_management.repository.UserRepository;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    public void initAdmin() {
        if(!userRepository.existsByUsername("admin")) {

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin12345"));
            admin.setFullName("System Admin");
            admin.setEmail("admin@admin.com");
            admin.setPhone("123456789");
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            admin.setCreatedAt(LocalDateTime.now());
            userRepository.save(admin);
        }
    }
}

package org.b2b_trade_order_management.service;

import lombok.RequiredArgsConstructor;
import org.b2b_trade_order_management.dto.user.UserResponseDto;
import org.b2b_trade_order_management.dto.password.ChangePasswordDto;
import org.b2b_trade_order_management.entity.Role;
import org.b2b_trade_order_management.entity.User;
import org.b2b_trade_order_management.exception.InvalidPasswordException;
import org.b2b_trade_order_management.exception.NotFoundException;
import org.b2b_trade_order_management.mapper.UserMapper;
import org.b2b_trade_order_management.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Page<UserResponseDto> getUsers(Role role, Pageable pageable) {

        Page<User> users;

        if (role != null) {
            users = userRepository.findByRoleAndDeletedFalse(role, pageable);
        } else {
            users = userRepository.findByDeletedFalse(pageable);
        }

        return users.map(UserMapper::toDto);
    }

    public void blockUser(Long id) {
        User user = getActiveUser(id);
        user.setBlocked(true);
        user.setEnabled(false);
        userRepository.save(user);
    }

    public void unblockUser(Long id) {
        User user = getActiveUser(id);
        user.setBlocked(false);
        user.setEnabled(true);
        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        User user = getActiveUser(id);
        user.setDeleted(true);
        userRepository.save(user);
    }

    public void changePassword(ChangePasswordDto dto,String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw new InvalidPasswordException("Old password is incorrect");
        }

        if(!dto.getNewPassword().equals((dto.getConfirmNewPassword()))){
            throw new InvalidPasswordException("Password must be the same");
        }

        if(passwordEncoder.matches(dto.getNewPassword(), user.getPassword())){
            throw new InvalidPasswordException("New password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);
    }

    private User getActiveUser(Long id){
        return userRepository.findById(id)
                .filter(u -> !u.isDeleted())
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

}

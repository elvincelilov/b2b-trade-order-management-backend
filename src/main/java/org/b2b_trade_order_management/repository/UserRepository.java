package org.b2b_trade_order_management.repository;

import org.b2b_trade_order_management.entity.Role;
import org.b2b_trade_order_management.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    Page<User> findByRoleAndDeletedFalse(Role role, Pageable pageable);

    Page<User> findByDeletedFalse(Pageable pageable);
}

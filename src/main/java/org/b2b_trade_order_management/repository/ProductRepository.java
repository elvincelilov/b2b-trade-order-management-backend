package org.b2b_trade_order_management.repository;

import org.b2b_trade_order_management.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByProductCode(String productCode);

    Page<Product> findByDeletedFalseAndActiveTrue(Pageable pageable);

    Page<Product> findByDeletedFalseAndProductNameContainingIgnoreCase(
            String name, Pageable pageable
    );

    Page<Product> findByDeletedFalseAndActiveFalse(Pageable pageable);
}

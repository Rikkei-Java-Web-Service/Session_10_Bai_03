package com.rikkei.bai3.repository;
import com.rikkei.bai3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);
    
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity - :amount WHERE p.sku = :sku")
    int decreaseQuantity(String sku, Long amount);
    
    List<Product> findByQuantityLessThan(Long quantity);
}

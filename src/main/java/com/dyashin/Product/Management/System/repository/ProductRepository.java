package com.dyashin.Product.Management.System.repository;

import com.dyashin.Product.Management.System.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    Optional<Object> findById(String id);
}

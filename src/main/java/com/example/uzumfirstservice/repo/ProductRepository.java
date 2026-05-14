package com.example.uzumfirstservice.repo;


import com.example.uzumfirstservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query(value = "select p.* from product p where p.name = :name", nativeQuery = true)
    Product findByName(String name);
}

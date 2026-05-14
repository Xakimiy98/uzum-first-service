package com.example.uzumfirstservice.repo;

import com.example.uzumfirstservice.entity.Price;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceRepository extends JpaRepository<Price, Long> {
}

package com.example.uzumfirstservice.repo;

import com.example.uzumfirstservice.entity.Card;
import com.example.uzumfirstservice.projections.CardProjection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card, Long> {


    CardProjection findCardByCardNumber(String cardNumber);


    CardProjection getAllCardsByUserId(Long userId);
}

package com.example.uzumfirstservice.entity;

import com.example.uzumfirstservice.enums.CardRole;
import com.example.uzumfirstservice.model.CardResponseDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cards")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cardNumber;
    private String validityPeriod;
    private Double balance;
    private CardRole role;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Card(User user, CardResponseDTO response) {
        this.cardNumber = response.getCardNumber();
        this.validityPeriod = response.getValidityPeriod();
        this.balance = 0.0;
        this.user = user;
        this.role = CardRole.TOPAY;
    }
}

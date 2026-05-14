package com.example.uzumfirstservice.entity;

import com.example.uzumfirstservice.model.PriceResponseDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Table(name = "price")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Price {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime savedPriceDateTime;
    private Double price;
    private String currency;
    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "product_attribute_id")
    private ProductAttribute productAttribute;

    public Price(PriceResponseDTO priceResponse) {
        this.savedPriceDateTime = LocalDateTime.now();
        this.price = priceResponse.getPrice();
        this.currency = priceResponse.getCurrency();
        this.active = true;


    }
}

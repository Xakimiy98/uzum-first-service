package com.example.uzumfirstservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductAttribute {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToMany(mappedBy = "productAttribute", cascade = CascadeType.ALL)
    private List<Order> order;
    @ManyToOne
    @JoinColumn(name = "attribute_id")
    private Attribute attribute;
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    @OneToMany(mappedBy = "productAttribute", cascade = CascadeType.ALL)
    private List<Price> prices = new ArrayList<>();


    public ProductAttribute(Product product,
                            Attribute attribute) {
        this.attribute = attribute;
        this.product = product;

    }
}

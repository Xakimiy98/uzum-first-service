package com.example.uzumfirstservice.entity;


import com.example.uzumfirstservice.model.ProductResponseDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer countOfProduct;
    @ManyToOne
    private Category category;



    public Product(ProductResponseDTO response) {
        this.name = response.getName();
        this.countOfProduct = response.getCountOfProduct();


    }


}

package com.example.uzumfirstservice.entity;

import com.example.uzumfirstservice.model.AttributeResponseDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "attribute")
@Getter
@Setter
@NoArgsConstructor
public class Attribute {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String color;
    private String size;
    private String brand;


    public Attribute(AttributeResponseDTO attributeResponse) {
        this.color = attributeResponse.getColor();
        this.size = attributeResponse.getSize();
        this.brand = attributeResponse.getBrand();
    }
}

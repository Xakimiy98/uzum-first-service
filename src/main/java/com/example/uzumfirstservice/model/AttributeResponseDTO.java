package com.example.uzumfirstservice.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AttributeResponseDTO {
    private Long id;
    private String color;
    private String size;
    private String brand;
}

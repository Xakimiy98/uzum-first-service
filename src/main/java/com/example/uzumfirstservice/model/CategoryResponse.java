package com.example.uzumfirstservice.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponse {
    private CategoryResponseDTO categoryResponseDTO;
    private ProductResponseDTO productResponseDTO;
    private AttributeResponseDTO attributeResponseDTO;
    private PriceResponseDTO priceResponseDTO;
}

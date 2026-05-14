package com.example.uzumfirstservice.model;


import com.example.uzumfirstservice.projections.ProductAttributeProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductAttributeModel {
    private Long id;
    private AttributeResponseDTO attribute;
    private ProductResponseDTO product;
    private List<PriceResponseDTO> prices = new ArrayList<>();

    public static ProductAttributeModel map(ProductAttributeProjection p) {

        ProductAttributeModel model = new ProductAttributeModel();
        model.setId(p.getId());

        // Product
        ProductResponseDTO product = new ProductResponseDTO();
        product.setId(p.getProductId());
        product.setName(p.getProductName());
        model.setProduct(product);

        // Attribute
        AttributeResponseDTO attr = new AttributeResponseDTO();
        attr.setId(p.getAttributeId());
        attr.setColor(p.getAttributeColor());
        attr.setSize(p.getAttributeSize());
        attr.setBrand(p.getAttributeBrand());
        model.setAttribute(attr);

        // Price
        PriceResponseDTO price = new PriceResponseDTO();
        price.setId(p.getPriceId());
        price.setPrice(p.getPricePrice());
        price.setCurrency(p.getPriceCurrency());

        model.getPrices().add(price);

        return model;
    }
}



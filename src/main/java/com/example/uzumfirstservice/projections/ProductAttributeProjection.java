package com.example.uzumfirstservice.projections;

import java.util.List;

public interface ProductAttributeProjection {
    Long getId();
    Long getProductId();
    String getProductName();
    Long getAttributeId();
    String getAttributeColor();
    String getAttributeSize();
    String getAttributeBrand();
    Long getPriceId();
    Double getPricePrice();
    String getPriceCurrency();
}

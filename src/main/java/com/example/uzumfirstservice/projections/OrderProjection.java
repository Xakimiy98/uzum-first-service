package com.example.uzumfirstservice.projections;

public interface OrderProjection {
    Long getId();
    Double getPrice();
    String getCurrency();
    AttributeProjection getAttribute();
}

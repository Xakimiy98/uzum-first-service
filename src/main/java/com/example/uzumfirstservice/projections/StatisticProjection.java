package com.example.uzumfirstservice.projections;

import java.time.LocalDateTime;

public interface StatisticProjection {
    String getProductName();
    String getCurrencyOfPrice();
    Double getBoughtPriceOfProduct();
    Double getPriceOfProduct();
    Integer getCountOfSoldProduct();
    LocalDateTime getPriceChangeTime();
    LocalDateTime getTimeOfSold();
    Integer getQuantityOfRemainingProduction();

}

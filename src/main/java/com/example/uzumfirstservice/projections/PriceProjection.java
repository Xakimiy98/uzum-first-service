package com.example.uzumfirstservice.projections;

import java.time.LocalDateTime;

public interface PriceProjection {
     Long geItd();
     LocalDateTime getSavedPriceDateTime();
     Double getPrice();
     String getCurrency();
     Boolean getActive();

}

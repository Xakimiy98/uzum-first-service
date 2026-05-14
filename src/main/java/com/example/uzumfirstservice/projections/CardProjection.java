package com.example.uzumfirstservice.projections;

import com.example.uzumfirstservice.enums.CardRole;

public interface CardProjection {
    Long getId();
    String getCardNumber();
    String getValidityPeriod();
    Double getBalance();
    CardRole getRole();


}

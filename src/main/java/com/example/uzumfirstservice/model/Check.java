package com.example.uzumfirstservice.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Check {
    private LocalDateTime date;
    private String cardNumber;
    private Double balance;

}

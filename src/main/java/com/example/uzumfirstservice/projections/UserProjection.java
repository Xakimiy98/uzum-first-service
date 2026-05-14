package com.example.uzumfirstservice.projections;

import com.example.uzumfirstservice.enums.Role;

import java.time.LocalDateTime;

public interface UserProjection {
    Long getId();
    String getFirstName();
    String getLastName();
    String getEmail();
    String getPassword();
    String getVerificationCode();
    LocalDateTime getValidCode();
    Integer getAge();
    String getPhoneNumber();
    String getAddress();
    Role getRole();
    boolean getIsValid();

}

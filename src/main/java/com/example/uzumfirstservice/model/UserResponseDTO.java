package com.example.uzumfirstservice.model;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserResponseDTO {
    private String firstName;
    private String lastName;
    @NotBlank(message = "Email bo'sh bo'lishi kerak emas")
    @Email(message = "Email noto'g'ri ")
    private String email;
    private String password;
    private Integer age;
    private String phoneNumber;
    private String address;
}
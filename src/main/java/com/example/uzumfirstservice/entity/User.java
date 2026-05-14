package com.example.uzumfirstservice.entity;

import com.example.uzumfirstservice.enums.Role;
import com.example.uzumfirstservice.model.UserResponseDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String verificationCode;
    private LocalDateTime validCode;
    private Integer age;
    private String phoneNumber;
    private String address;
    private Role role;
    private boolean isValid;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Card> cards;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;




    public User(UserResponseDTO response) {
        this.firstName = response.getFirstName();
        this.lastName = response.getLastName();
        this.email = response.getEmail();
        this.age = response.getAge();
        this.phoneNumber = response.getPhoneNumber();
        this.address = response.getAddress();
        this.role = Role.USER;
    }
}

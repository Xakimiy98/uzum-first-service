package com.example.uzumfirstservice.controller;

import com.example.uzumfirstservice.model.UserResponseDTO;
import com.example.uzumfirstservice.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@Valid @RequestBody UserResponseDTO response){
        return authService.register(response);
    }

    @PostMapping("/code-check")
    public String codeCheck(@RequestParam String email,
                            @RequestParam String code){
        return authService.verifyCode(email,code);
    }
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password){
        return authService.login(email, password);
    }
    @PostMapping("/resend")
    public void resend(@RequestParam String email){
        authService.reSendVerificationCode(email);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/set-role")
    public void setRoleToUser(Long userId){
        authService.setRole(userId);
    }

}

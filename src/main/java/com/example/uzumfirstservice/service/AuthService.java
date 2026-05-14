package com.example.uzumfirstservice.service;

import com.example.uzumfirstservice.entity.User;
import com.example.uzumfirstservice.enums.Role;
import com.example.uzumfirstservice.exceptions.InsufficientBalanceException;
import com.example.uzumfirstservice.model.UserResponseDTO;
import com.example.uzumfirstservice.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;


@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final EmailSenderService emailSenderService;
    private final MyUserDetailsService myUserDetailsService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public String register(UserResponseDTO response) {
        if (userRepository.existsByEmail(response.getEmail())) {
            throw new RuntimeException("Email mavjud.");
        }
        User user = new User(response);
        user.setPassword(encoder.encode(response.getPassword()));
        user.setVerificationCode(generateCode());
        user.setValidCode(LocalDateTime.now().plusMinutes(5));
        user.setValid(false);
        user.setOrders(new ArrayList<>());
        userRepository.save(user);

        emailSenderService.sendVerificationCode(
                user.getEmail(), user.getVerificationCode());

        return "Verification code send.";

    }

    public String verifyCode(String email, String code) {
        User user = userRepository.findUserByEmail(email);
        if (user == null) {
            return "Ushbu emailda user mavjud emas.";
        }
        System.out.println("dfdehdth");
        if (user.getValidCode().isBefore(LocalDateTime.now().minusMinutes(5))) {
            user.setVerificationCode(generateCode());
            user.setValidCode(LocalDateTime.now().plusMinutes(5));
            emailSenderService.sendVerificationCode(user.getEmail(), user.getVerificationCode());
        }
        if (user.getVerificationCode().equals(code)) {

            user.setValid(true);
            userRepository.save(user);

            UserDetails userDetails =
                    myUserDetailsService.loadUserByUsername(user.getEmail());

            return jwtService.generateToken(userDetails);

        }


        return "Nimadur hato bo'ldi.";
    }

    public void reSendVerificationCode(String email){
        User user = userRepository.findUserByEmail(email);
        user.setVerificationCode(generateCode());
        user.setValidCode(LocalDateTime.now().plusMinutes(5));
        emailSenderService.sendVerificationCode(user.getEmail(), user.getVerificationCode());
    }

    private String generateCode() {
        return String.valueOf((int) (Math.random() * 900000) + 100000);

    }



    public String login(String email, String password) {
        User user = userRepository.findUserByEmail(email);
        if (user == null || !user.isValid()) {
            return "Email or password wrong ";
        }
        if (!encoder.matches(password, user.getPassword())) {
            return "Email or password wrong ";
        }
        Authentication authenticate = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(email, password));

        UserDetails userDetails = (UserDetails) authenticate.getPrincipal();
        assert userDetails != null;
        return jwtService.generateToken(userDetails);
    }

    public void setRole(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new InsufficientBalanceException("User Not Found")
        );
        user.setRole(Role.ORGANIZATION);
        userRepository.save(user);
    }
}

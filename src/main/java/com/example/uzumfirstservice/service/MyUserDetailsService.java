package com.example.uzumfirstservice.service;

import com.example.uzumfirstservice.entity.User;
import com.example.uzumfirstservice.repo.UserRepository;
import com.example.uzumfirstservice.security.MyUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {
        User user = userRepository.findUserByEmail(email);
        if (user == null){
           throw new RuntimeException("User not found");
        }
        return new MyUserDetails(user);
    }
}

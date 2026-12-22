package com.curioziti.backend.security;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.curioziti.backend.user.User;
import com.curioziti.backend.user.UserRepository;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;

    DatabaseUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDetails loadUserByUsername(String username) {
        Optional<User> userOptional = userRepository.findByEmail(username);
        User user = userOptional.orElseThrow(() -> new UsernameNotFoundException("username not found"));
        return org.springframework.security.core.userdetails.User.withUsername(username)
                .password(user.getPasswordHash())
                .roles("USER")
                .build();
    }
}

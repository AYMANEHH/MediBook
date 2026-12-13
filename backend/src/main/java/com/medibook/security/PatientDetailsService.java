package com.medibook.security;

import com.medibook.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public record PatientDetailsService(UserRepository users) implements UserDetailsService {
    public UserDetails loadUserByUsername(String email) {
        var u = users.byEmail(email).orElseThrow(() -> new UsernameNotFoundException("Compte inconnu"));
        return User.withUsername(u.getEmail()).password(u.getPasswordHash()).disabled(!u.getEnabled())
                .roles(u.roles().stream().map(Enum::name).toArray(String[]::new)).build();
    }
}

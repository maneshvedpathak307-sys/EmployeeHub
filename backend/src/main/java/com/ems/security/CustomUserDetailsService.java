package com.ems.security;

import com.ems.entity.User;
import com.ems.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String loginId)
            throws UsernameNotFoundException {

        if (loginId == null || loginId.trim().isEmpty()) {
            throw new UsernameNotFoundException(
                    "Username or email is required"
            );
        }

        String identifier = loginId.trim();

        User user = userRepository
                .findByUsernameIgnoreCaseOrEmailIgnoreCase(
                        identifier,
                        identifier
                )
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found: " + identifier
                        )
                );

        if (user.getRole() == null ||
                user.getRole().getRoleName() == null) {

            throw new UsernameNotFoundException(
                    "User role is not configured"
            );
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Boolean.TRUE.equals(user.getEnabled()),
                true,
                true,
                true,
                Collections.singletonList(
                        new SimpleGrantedAuthority(
                                "ROLE_" + user.getRole().getRoleName()
                        )
                )
        );
    }
}
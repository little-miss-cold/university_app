package com.example.uniapp.service;

import com.example.uniapp.config.CustomUserDetails;
import com.example.uniapp.exception.ResourceNotFoundException;
import com.example.uniapp.model.AuthInfo;
import com.example.uniapp.repository.AuthInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private AuthInfoRepository authInfoRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Existing email lookup
        return authInfoRepository.findByLogin(username)
            .map(CustomUserDetails::new)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

    public UserDetails loadUserByUserId(Long userId) {
        return authInfoRepository.findById(userId)
            .map(CustomUserDetails::new)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
package com.example.uniapp.service;

import com.example.uniapp.config.CustomUserDetails;
import com.example.uniapp.config.JwtUtils;
import com.example.uniapp.dto.JwtResponse;
import com.example.uniapp.dto.LoginRequest;
import com.example.uniapp.dto.SignupRequest;
import com.example.uniapp.exception.BadRequestException;
import com.example.uniapp.model.AuthInfo;
import com.example.uniapp.repository.AuthInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthService {
    @Autowired
    private AuthInfoRepository authInfoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    public void signup(SignupRequest signupRequest) {
        if (authInfoRepository.existsByLogin(signupRequest.getEmail())) {
            throw new BadRequestException("Email already registered");
        }

        AuthInfo authInfo = new AuthInfo();
        authInfo.setLogin(signupRequest.getEmail());
        authInfo.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        authInfo.setUserType(signupRequest.getUserType());

        authInfoRepository.save(authInfo);
    }

    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String jwt = jwtUtils.generateJwtToken(authentication);  // Uses userId from above
        
        return new JwtResponse(jwt, "Bearer", userDetails.getUserId(), 
                            userDetails.getUsername(), userDetails.getUserType());
    }
}
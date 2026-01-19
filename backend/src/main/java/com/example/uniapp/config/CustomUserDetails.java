package com.example.uniapp.config;

import com.example.uniapp.model.AuthInfo;
import com.example.uniapp.model.UserType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class CustomUserDetails implements UserDetails {

    private final Long userId;
    private final String username;
    private final String password;
    private final UserType userType;

    public CustomUserDetails(AuthInfo authInfo) {
        this.userId = authInfo.getUserId();
        this.username = authInfo.getLogin();
        this.password = authInfo.getPassword();
        this.userType = authInfo.getUserType();
    }

    public Long getUserId() {
        return userId;
    }

    public UserType getUserType() {
        return userType;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Map domain userType to a Spring Security role
        String role = (userType == UserType.TEACHER) ? "ROLE_TEACHER" : "ROLE_STUDENT";
        return Collections.singletonList(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getPassword() {
        return password; // already hashed in the database
    }

    @Override
    public String getUsername() {
        return username; // login (email)
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // adjust if you implement expiration
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // adjust if you implement locking
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // adjust if you implement credential expiry
    }

    @Override
    public boolean isEnabled() {
        return true; // adjust if you implement user disabling
    }
}

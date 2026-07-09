package com.logix.saas.company.logistics.config;

import com.logix.saas.company.logistics.model.User;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public class CustomPrinciple implements UserDetails, OAuth2User {
    private final String email;
    private final String password;
    @Getter
    private final String tenantId;
    private final List<GrantedAuthority> authorities;
    private Map<String, Object> attributes;

    public CustomPrinciple(User user) {
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.tenantId = user.getTenantId().getId();
        // Roles like ROLE_ADMIN (tenant owner) or ROLE_USER (normal employee)
        this.authorities = List.of(new SimpleGrantedAuthority(user.getRole()));
    }

    public CustomPrinciple(User user,Map<String, Object> attributes) {
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.tenantId = user.getTenantId().getId();
        // Roles like ROLE_ADMIN (tenant owner) or ROLE_USER (normal employee)
        this.authorities = List.of(new SimpleGrantedAuthority(user.getRole()));
        this.attributes= attributes;
    }

    @Override
    public Map<String, Object> getAttributes() {
        return this.attributes;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getName() {
        return "";
    }
}

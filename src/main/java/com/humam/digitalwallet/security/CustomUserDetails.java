package com.humam.digitalwallet.security;

import com.humam.digitalwallet.entity.WalletUser;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails{

    private final WalletUser walletUser;

    public CustomUserDetails(WalletUser walletUser){
        this.walletUser=walletUser;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority("ROLE_"+walletUser.getRole().name())
        );
    }

    @Override
    public @Nullable String getPassword() {
        return walletUser.getPassword();
    }

    @Override
    public String getUsername() {
        return walletUser.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

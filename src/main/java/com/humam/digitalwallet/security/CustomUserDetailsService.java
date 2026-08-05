package com.humam.digitalwallet.security;

import com.humam.digitalwallet.entity.WalletUser;
import com.humam.digitalwallet.repository.WalletUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final WalletUserRepository walletUserRepository;

    public CustomUserDetailsService(WalletUserRepository walletUserRepository){
        this.walletUserRepository=walletUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        WalletUser walletUser=walletUserRepository
                .findByEmail(username)
                .orElseThrow(()->
                        new UsernameNotFoundException(
                                "User not found with this email: "+username
                        ));

        return new CustomUserDetails(walletUser);
    }
}

package com.humam.digitalwallet.controller;

import com.humam.digitalwallet.dto.response.WalletResponse;
import com.humam.digitalwallet.entity.Wallet;
import com.humam.digitalwallet.repository.WalletUserRepository;
import com.humam.digitalwallet.service.WalletService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    private final WalletService walletService;
    private final WalletUserRepository walletUserRepository;

    public WalletController(
            WalletService walletService,
            WalletUserRepository walletUserRepositor){

        this.walletService=walletService;
        this.walletUserRepository=walletUserRepositor;
    }

    @GetMapping
    public WalletResponse getMyWallet(Authentication authentication){

        String email= authentication.getName();

        Long userId= walletUserRepository.findByEmail(email)
                .orElseThrow(()->
                        new RuntimeException("User not found")
                )
                .getId();

        return walletService.getWalletByUserId(userId);

    }

}

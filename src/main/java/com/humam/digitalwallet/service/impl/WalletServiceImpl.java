package com.humam.digitalwallet.service.impl;

import com.humam.digitalwallet.dto.response.WalletResponse;
import com.humam.digitalwallet.entity.Wallet;
import com.humam.digitalwallet.exception.WalletNotFoundException;
import com.humam.digitalwallet.repository.WalletRepository;
import com.humam.digitalwallet.service.WalletService;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    public WalletServiceImpl(WalletRepository walletRepository){
        this.walletRepository=walletRepository;
    }

    @Override
    public WalletResponse getWalletByUserId(Long userId){

        Wallet wallet = walletRepository.findByWalletUserId(userId)
                .orElseThrow(()->
                        new WalletNotFoundException("Wallet not found for user: "+userId)
                );
        return WalletResponse.builder()
                .id(wallet.getId())
                .balance(wallet.getBalance())
                .createdAt(wallet.getCreatedAt())
                .updatedAt(wallet.getUpdatedAt())
                .build();
    }

}

package com.humam.digitalwallet.repository;

import com.humam.digitalwallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {

    Optional<Wallet> findByWalletUserId(Long userId);

    Optional<Wallet> findByWalletUserEmail(String email);

}

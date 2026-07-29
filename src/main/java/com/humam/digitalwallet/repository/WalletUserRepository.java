package com.humam.digitalwallet.repository;

import com.humam.digitalwallet.entity.WalletUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletUserRepository extends JpaRepository<WalletUser, Long> {

    Optional<WalletUser> findByEmail(String email);

}

package com.humam.digitalwallet.service.impl;

import com.humam.digitalwallet.dto.request.RegisterUserRequest;
import com.humam.digitalwallet.dto.response.RegisterUserResponse;
import com.humam.digitalwallet.entity.WalletUser;
import com.humam.digitalwallet.enums.Role;
import com.humam.digitalwallet.exception.UserAlreadyExistsException;
import com.humam.digitalwallet.repository.WalletUserRepository;
import com.humam.digitalwallet.service.WalletUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WalletUserServiceImpl implements WalletUserService {

    private final WalletUserRepository walletUserRepository;

    private final PasswordEncoder passwordEncoder;

    public WalletUserServiceImpl(WalletUserRepository wallerUserRepository,
                                 PasswordEncoder passwordEncoder){
        this.walletUserRepository=wallerUserRepository;
        this.passwordEncoder=passwordEncoder;
    }

    @Override
    public RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest){
        Optional<WalletUser> existingUser =
                walletUserRepository.findByEmail(registerUserRequest.getEmail());
        if(existingUser.isPresent()){
            //throw exception
            throw new UserAlreadyExistsException(
                    "User already exists with email: "+registerUserRequest.getEmail()
            );
        }

        WalletUser walletUser = WalletUser.builder()
                .fullName(registerUserRequest.getFullName())
                .email(registerUserRequest.getEmail())
                .password(passwordEncoder.encode(registerUserRequest.getPassword()))
                .role(Role.USER)
                .build();

        WalletUser savedUser= walletUserRepository.save(walletUser);

        return RegisterUserResponse.builder()
                .id(savedUser.getId())
                .fullName(savedUser.getFullName())
                .email(savedUser.getEmail())
                .message("User registered successfully")
                .build();
    }

}

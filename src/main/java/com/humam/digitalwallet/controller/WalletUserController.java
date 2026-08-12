package com.humam.digitalwallet.controller;

import com.humam.digitalwallet.dto.request.LoginRequest;
import com.humam.digitalwallet.dto.request.RegisterUserRequest;
import com.humam.digitalwallet.dto.response.LoginResponse;
import com.humam.digitalwallet.dto.response.RegisterUserResponse;
import com.humam.digitalwallet.service.WalletUserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class WalletUserController {

    private final WalletUserService walletUserService;

    public WalletUserController(WalletUserService walletUserService){
        this.walletUserService=walletUserService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> registerUser(
            @Valid @RequestBody RegisterUserRequest request){

        RegisterUserResponse response =walletUserService.registerUser(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @Valid @RequestBody LoginRequest loginRequest){

        return ResponseEntity.ok(
                walletUserService.loginUser(loginRequest)
        );

    }

    @GetMapping("/me")
    public ResponseEntity<String> getCurrentUser(Authentication authentication){

        return ResponseEntity.ok(
                "Logged in as: "+ authentication.getName()
        );

    }

}

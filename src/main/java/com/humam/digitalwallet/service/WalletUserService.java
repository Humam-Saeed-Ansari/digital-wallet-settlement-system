package com.humam.digitalwallet.service;

import com.humam.digitalwallet.dto.request.LoginRequest;
import com.humam.digitalwallet.dto.request.RegisterUserRequest;
import com.humam.digitalwallet.dto.response.LoginResponse;
import com.humam.digitalwallet.dto.response.RegisterUserResponse;

public interface WalletUserService {

    RegisterUserResponse registerUser(RegisterUserRequest request);

    LoginResponse loginUser(LoginRequest loginRequest);

}

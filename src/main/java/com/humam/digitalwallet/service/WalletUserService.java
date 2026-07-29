package com.humam.digitalwallet.service;

import com.humam.digitalwallet.dto.request.RegisterUserRequest;
import com.humam.digitalwallet.dto.response.RegisterUserResponse;

public interface WalletUserService {

    RegisterUserResponse registerUser(RegisterUserRequest request);

}

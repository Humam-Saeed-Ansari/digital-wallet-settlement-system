package com.humam.digitalwallet.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RegisterUserResponse {

    private Long id;
    private String fullName;
    private String email;
    private String message;

}

package com.humam.digitalwallet.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @Email(message="Invalid email format")
    @Email(message="Email is required")
    private String email;

    @NotBlank(message="Password is required")
    private String password;

}

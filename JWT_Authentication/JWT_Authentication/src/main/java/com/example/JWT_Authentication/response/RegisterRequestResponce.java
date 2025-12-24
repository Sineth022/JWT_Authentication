package com.example.JWT_Authentication.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestResponce {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
}

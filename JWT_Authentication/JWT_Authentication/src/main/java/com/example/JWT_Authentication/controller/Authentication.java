package com.example.JWT_Authentication.controller;

import com.example.JWT_Authentication.response.AuthenticationRequestResponce;
import com.example.JWT_Authentication.response.AuthenticationResponse;
import com.example.JWT_Authentication.response.RegisterRequestResponce;
import com.example.JWT_Authentication.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class Authentication {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse>register(@RequestBody RegisterRequestResponce request){
        return ResponseEntity.ok(authenticationService.register(request));
    }
    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse>register(@RequestBody AuthenticationRequestResponce request){
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }
}

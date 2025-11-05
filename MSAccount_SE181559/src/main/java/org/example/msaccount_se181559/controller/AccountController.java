package org.example.msaccount_se181559.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.msaccount_se181559.dto.LoginRequest;
import org.example.msaccount_se181559.dto.LoginResponse;
import org.example.msaccount_se181559.service.AccountService;
import org.example.msaccount_se181559.util.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody @Valid LoginRequest request) {
        LoginResponse response = accountService.login(request);
        return ResponseEntity.ok(ApiResponse.ok("Login success", response));
    }
}

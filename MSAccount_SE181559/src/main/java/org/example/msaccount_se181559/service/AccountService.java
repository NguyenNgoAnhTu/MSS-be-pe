package org.example.msaccount_se181559.service;

import org.example.msaccount_se181559.dto.LoginRequest;
import org.example.msaccount_se181559.dto.LoginResponse;

public interface AccountService {
    LoginResponse login(LoginRequest request);
}

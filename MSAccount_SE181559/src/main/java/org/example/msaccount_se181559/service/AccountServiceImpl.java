package org.example.msaccount_se181559.service;

import org.example.msaccount_se181559.dto.LoginRequest;
import org.example.msaccount_se181559.dto.LoginResponse;
import org.example.msaccount_se181559.model.SystemAccounts;
import org.example.msaccount_se181559.repository.AccountRepository;
import org.example.msaccount_se181559.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final JwtUtil jwtUtil;
    @Override
    public LoginResponse login(LoginRequest request) {
        SystemAccounts account = accountRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        if (!account.isActive()) {
            throw new RuntimeException("Account is inactive");
        }
        if (!request.getPassword().equals(account.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        String token = jwtUtil.generateToken(account);

        return new LoginResponse(
                token,
                account.getAccountId(),
                account.getEmail(),
                account.getRole()
        );
    }
}

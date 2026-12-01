package com.demo.auth;

import java.time.Instant;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.demo.user.UserProfile;
import com.demo.user.UserRepository;

@Service
@Transactional(readOnly = true)
public class AuthService {
    private static final String USER_ROLE = "USER";

    private final UserRepository userRepository;
    private final AuthAccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final long tokenTtlSeconds;

    public AuthService(UserRepository userRepository, AuthAccountRepository accountRepository,
            PasswordEncoder passwordEncoder, TokenService tokenService,
            @Value("${jwt.expiration-seconds:3600}") long tokenTtlSeconds) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
        if (tokenTtlSeconds <= 0) {
            throw new IllegalArgumentException("JWT expiration must be positive");
        }
        this.tokenTtlSeconds = tokenTtlSeconds;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.email());
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists");
        }
        if (userRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this phone number already exists");
        }

        UserProfile user = userRepository.save(request.toUserProfile());
        AuthAccount account = accountRepository.save(new AuthAccount(
                user, passwordEncoder.encode(request.password()), USER_ROLE));
        return createResponse(account);
    }

    public AuthResponse login(LoginRequest request) {
        AuthAccount account = accountRepository.findByUserEmailIgnoreCase(normalizeEmail(request.email()))
                .orElseThrow(AuthService::invalidCredentials);
        if (!passwordEncoder.matches(request.password(), account.getPasswordHash())) {
            throw invalidCredentials();
        }
        return createResponse(account);
    }

    private AuthResponse createResponse(AuthAccount account) {
        UserProfile user = account.getUser();
        Instant now = Instant.now();
        String token = tokenService.createToken(user.getEmail(), account.getRole(), now, tokenTtlSeconds);
        return new AuthResponse(token, "Bearer", tokenTtlSeconds, user.getId(), user.getEmail(), account.getRole());
    }

    private static String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private static ResponseStatusException invalidCredentials() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
    }
}

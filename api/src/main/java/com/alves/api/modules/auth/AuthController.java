package com.alves.api.modules.auth;

import com.alves.api.modules.auth.dto.AuthResponse;
import com.alves.api.modules.auth.dto.LoginRequest;
import com.alves.api.modules.auth.dto.RegisterRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody @Valid RegisterRequest body){
        return authService.register(body);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody @Valid LoginRequest body){
        return authService.login(body);
    }
}

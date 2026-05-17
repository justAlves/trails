package com.alves.api.modules.auth;

import com.alves.api.modules.auth.dto.AuthResponse;
import com.alves.api.modules.auth.dto.LoginRequest;
import com.alves.api.modules.auth.dto.RegisterRequest;
import com.alves.api.modules.user.User;
import com.alves.api.modules.user.UserRepository;
import com.alves.api.shared.exception.ConflictException;
import com.alves.api.shared.exception.UnauthorizedException;
import com.alves.api.shared.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest request){
        if(userRepository.existsByEmail(request.email())){
            throw new ConflictException("Email already in use");
        }

        String hashPassword = passwordEncoder.encode(request.password());

        User user = userRepository.save(request.toEntity(hashPassword));

        String token = jwtService.generateToken(user.getId());

        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.email()).orElseThrow(
                    () ->
                    new UnauthorizedException("Credentials Invalid")
                );

        boolean passwordIsValid = passwordEncoder.matches(request.password(), user.getPassword());

        if(!passwordIsValid){
            throw new UnauthorizedException("Credentials Invalid");
        }

        String token = jwtService.generateToken(user.getId());

        return new AuthResponse(token);
    }
}

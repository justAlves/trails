package com.alves.api.shared.security;

import com.alves.api.modules.user.User;
import com.alves.api.modules.user.UserRepository;
import com.alves.api.shared.exception.NotFoundException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String headerToken = request.getHeader("Authorization");

        if (headerToken == null || !headerToken.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = headerToken.substring(7);

        boolean isValid = jwtService.isValid(token);

        if(!isValid){
            filterChain.doFilter(request, response);
            return;
        }

        String sub = jwtService.extractSub(token);
        User user = userRepository.findById(sub).orElse(null);

        if (user == null) {
            filterChain.doFilter(request, response);
            return;
        }

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
        );



        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        sub,
                        null,
                        authorities
                );

        SecurityContextHolder.getContext().setAuthentication(auth);
        filterChain.doFilter(request, response);
    }
}

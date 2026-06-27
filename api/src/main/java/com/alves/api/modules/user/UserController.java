package com.alves.api.modules.user;


import com.alves.api.modules.user.dto.CreateUserRequest;
import com.alves.api.modules.user.dto.UserResponse;
import com.alves.api.shared.exception.UnauthorizedException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> findAll(){
        return userService.findAll();
    }

    @GetMapping("/me")
    public UserResponse getMe(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("Not authenticated");
        }

        String id = (String) authentication.getPrincipal();

        return userService.findById(id);

    }

    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable String id){
        return userService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@RequestBody @Valid CreateUserRequest user){
        return userService.create(user);
    }
}

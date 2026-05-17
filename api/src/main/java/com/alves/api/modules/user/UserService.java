package com.alves.api.modules.user;

import com.alves.api.modules.user.dto.CreateUserRequest;
import com.alves.api.modules.user.dto.UserResponse;
import com.alves.api.shared.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<UserResponse> findAll(){
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    public UserResponse findById(String id){
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException(String.format("User with id: %s not found", id)));

        return UserResponse.from(user);
    }

    public UserResponse create(CreateUserRequest body){
        User user = body.toEntity();
        User saved = userRepository.save(user);
        return UserResponse.from(saved);
    }
}

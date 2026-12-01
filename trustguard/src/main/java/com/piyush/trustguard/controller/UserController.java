package com.piyush.trustguard.controller;

import com.piyush.trustguard.dto.RegisterRequest;
import com.piyush.trustguard.dto.RegisterResponse;
import com.piyush.trustguard.entity.User;
import com.piyush.trustguard.service.AuthService;
import com.piyush.trustguard.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController
{
    private final UserRepository userRepository;
    private final AuthService authService;

    public UserController(UserRepository userRepository, AuthService authService) {
        this.userRepository = userRepository;
        this.authService = authService;
    }

    @PostMapping
    public RegisterResponse createUser(@Valid @RequestBody RegisterRequest request)
    {
        return toResponse(authService.register(request));
    }

    @GetMapping
    public List<RegisterResponse> getUsers(Authentication authentication)
    {
        return userRepository.findByEmail(authentication.getName())
                .map(user -> List.of(toResponse(user)))
                .orElseGet(List::of);
    }

    private RegisterResponse toResponse(User user)
    {
        return new RegisterResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }
}

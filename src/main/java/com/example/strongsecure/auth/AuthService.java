package com.example.strongsecure.auth;

import com.example.strongsecure.Exception.ResourceNotFoundException;
import com.example.strongsecure.user.User;
import com.example.strongsecure.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    public void loginUser(LoginRequest loginRequest){
        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}

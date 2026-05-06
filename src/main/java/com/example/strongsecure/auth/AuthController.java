package com.example.strongsecure.auth;

import com.example.strongsecure.JwtUtil;
import com.example.strongsecure.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtUtil jwtUtil;
    @PostMapping
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest){

        return new ResponseEntity<>()
    }
}

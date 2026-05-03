package com.example.strongsecure.Credentials;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/credentials")
public class CredentialController {
    private final CredentialService service;

    @PostMapping
    public ResponseEntity<CredentialResponseDTO> createCredential(@RequestBody CredentialRequestDTO credentialRequestDTO){
        return ResponseEntity.ok(service.createCredential(credentialRequestDTO));
    }
    @GetMapping
    public ResponseEntity<List<CredentialResponseDTO>> getAllCredentails(){
        List<CredentialResponseDTO> credentials=service.getAllCredentials();
        return ResponseEntity.ok(credentials);
    }
    @DeleteMapping("/{Id}")
    public ResponseEntity<Void> deleteCredential(@PathVariable Long Id){
        service.deleteCredential(Id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/update/{Id}")
    public ResponseEntity<CredentialResponseDTO> updateCredential(@PathVariable Long Id,@RequestBody CredentialRequestDTO request){
        return ResponseEntity.ok(service.updateCredential(Id,request));
    }
}

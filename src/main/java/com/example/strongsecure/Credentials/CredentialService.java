package com.example.strongsecure.Credentials;

import java.util.List;


public interface CredentialService {
    CredentialResponseDTO createCredential(CredentialRequestDTO request);
    void deleteCredential(Long credentialId);
    List<CredentialResponseDTO> getAllCredentials();
    CredentialResponseDTO updateCredential(Long Id, CredentialRequestDTO request);
    List<CredentialResponseDTO> getProjectRelatedCredentials(Long projectId);
}

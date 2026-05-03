package com.example.strongsecure.Credentials;

import com.example.strongsecure.Project.Project;
import com.example.strongsecure.Project.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CredentialServiceImplementation implements CredentialService{
    private final CredentialRepository credentialRepository ;
    private final ProjectRepository projectRepository;

    @Override
    public CredentialResponseDTO createCredential(CredentialRequestDTO request) {
        Project project=projectRepository.findById(request.getProjectId()).orElseThrow(()-> new RuntimeException("project not found"));
        Credential credential=new Credential();
        credential.setUserName(request.getUserName());
        credential.setPassword(request.getPassword());
        credential.setHostName(request.getHostName());
        credential.setUrl(request.getUrl());
        credential.setProject(project);
        credential.setCreatedBy(request.getCreatedBy());
        Credential saved=credentialRepository.save(credential);
        return mapToResponse(saved);
    }

    @Override
    public void deleteCredential(Long credentialId) {
        credentialRepository.deleteById(credentialId);
    }

    @Override
    public List<CredentialResponseDTO> getAllCredentials() {
        return credentialRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CredentialResponseDTO updateCredential(Long Id, CredentialRequestDTO request) {
        Project project=projectRepository.findById(request.getProjectId()).orElseThrow(()-> new RuntimeException("project not found"));
        Credential credential=credentialRepository.findById(Id)
                .orElseThrow(()-> new RuntimeException("Credential not found"));
        credential.setUserName(request.getUserName());
        credential.setPassword(request.getPassword()); // later encrypt
        credential.setUrl(request.getUrl());
        credential.setHostName(request.getHostName());
        credential.setProject(project);
        Credential updated=credentialRepository.save(credential);
        return mapToResponse(updated);
    }

    @Override
    public List<CredentialResponseDTO> getProjectRelatedCredentials(Long projectId) {
        List<Credential> credentials =
                credentialRepository.findByProjectProjectId(projectId);
        return credentials.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private CredentialResponseDTO mapToResponse(Credential credential){
        CredentialResponseDTO credentialResponseDTO=new CredentialResponseDTO();
        credentialResponseDTO.setId(credential.getId());
        credentialResponseDTO.setUserName(credential.getUserName());
        credentialResponseDTO.setUrl(credential.getUrl());
        credentialResponseDTO.setHostName(credential.getHostName());
        credentialResponseDTO.setCreatedBy(credential.getCreatedBy());
        credentialResponseDTO.setProjectId(credential.getProject().getProjectId());
        return credentialResponseDTO;
    }
}

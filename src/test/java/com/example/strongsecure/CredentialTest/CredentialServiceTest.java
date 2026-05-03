package com.example.strongsecure.CredentialTest;

import com.example.strongsecure.Credentials.*;
import com.example.strongsecure.Project.Project;
import com.example.strongsecure.Project.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CredentialServiceTest {

    @Mock
    private CredentialRepository credentialRepository;

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private CredentialServiceImplementation service;

    @Test
    void shouldCreateCredentialSuccessfully() {

        CredentialRequestDTO request = new CredentialRequestDTO();
        request.setUserName("admin");
        request.setPassword("secret");
        request.setHostName("db-host");
        request.setUrl("jdbc:mysql");
        request.setProjectId(1L);
        request.setCreatedBy("rama");

        Project project = new Project();
        project.setProjectId(1L);

        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

        Credential saved = new Credential();
        saved.setId(1L);
        saved.setUserName("admin");
        saved.setProject(project);

        when(credentialRepository.save(any(Credential.class))).thenReturn(saved);

        CredentialResponseDTO response = service.createCredential(request);

        assertNotNull(response);
        assertEquals("admin", response.getUserName());
        verify(credentialRepository, times(1)).save(any(Credential.class));
    }
}
package com.example.strongsecure.Project;

import java.util.List;

public interface ProjectService {
    List<ProjectResponseDTO> getProjectsByUser(Long userId);
    public ProjectResponseDTO createProject(ProjectRequestDTO requestDTO);
}

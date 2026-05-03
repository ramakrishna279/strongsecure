package com.example.strongsecure.Project;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;
    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>>  getProjectsByUser(@PathVariable Long userId){
        List<ProjectResponseDTO> projects = projectService.getProjectsByUser(userId);
        return ResponseEntity.ok(projects);
    }
    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(@RequestBody ProjectRequestDTO projectRequestDTO){
        return  ResponseEntity.ok(projectService.createProject(projectRequestDTO));

    }


}

package com.example.strongsecure.Project;

import com.example.strongsecure.Department.Department;
import com.example.strongsecure.Department.DepartmentRepo;
import com.example.strongsecure.user.User;
import com.example.strongsecure.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProjectServiceImplementation implements ProjectService{

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final DepartmentRepo departmentRepo;
    @Override
    public List<ProjectResponseDTO> getProjectsByUser(Long userId) {

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not found"));

        List<Project> userProjects = projectRepository.findByDepartmentDepartmentId(user.getDepartment().getDepartmentId());

        return userProjects.stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public ProjectResponseDTO createProject(ProjectRequestDTO requestDTO) {
        Department department=departmentRepo.findById(requestDTO.getDepartmentId()).orElseThrow(()-> new RuntimeException("no dept found"));
        Project project=new Project();
        project.setProjectName(requestDTO.getProjectName());
        project.setDepartment(department);
        Project saved=projectRepository.save(project);

        ProjectResponseDTO response = new ProjectResponseDTO();
        response.setProjectId(saved.getProjectId());
        response.setProjectName(saved.getProjectName());
        response.setDepartmentName(department.getDepartmentName());

        return response;

    }
    private ProjectResponseDTO mapToResponse(Project project) {

        ProjectResponseDTO responseDTO = new ProjectResponseDTO();

        responseDTO.setProjectId(project.getProjectId());
        responseDTO.setProjectName(project.getProjectName());
        responseDTO.setDepartmentName(
                project.getDepartment().getDepartmentName()
        );
        responseDTO.setDepartmentName(
                project.getDepartment().getDepartmentName()
        );

        return responseDTO;
    }

}

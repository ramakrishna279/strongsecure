package com.example.strongsecure;

import com.example.strongsecure.Department.Department;
import com.example.strongsecure.Department.DepartmentRepo;
import com.example.strongsecure.Project.Project;
import com.example.strongsecure.Project.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProjectRepositoryTest {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private DepartmentRepo departmentRepository;

    @Test
    void shouldFindProjectsByDepartmentDepartmentId() {

        // Arrange
        Department dept = new Department(null, "Finance");
        departmentRepository.save(dept);

        Project project = new Project();
        project.setProjectName("Payroll");
        project.setDepartment(dept);

        projectRepository.save(project);

        // Act
        List<Project> result =
                projectRepository.findByDepartmentDepartmentId(dept.getDepartmentId());

        // Assert
        assertEquals(1, result.size());
        assertEquals("Payroll", result.get(0).getProjectName());
    }
}
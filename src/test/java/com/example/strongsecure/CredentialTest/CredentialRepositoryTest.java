package com.example.strongsecure.Credentials;

import com.example.strongsecure.Department.Department;
import com.example.strongsecure.Project.Project;
import com.example.strongsecure.Project.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CredentialRepositoryTest {

    @Autowired
    private CredentialRepository credentialRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private org.springframework.data.jpa.repository.JpaRepository<Department, Long> departmentRepository;

    @Test
    void shouldFindCredentialsByDepartment() {

        Department dept = new Department(null, "IT");
        departmentRepository.save(dept);

        Project project = new Project();
        project.setProjectName("Infra");
        project.setDepartment(dept);
        projectRepository.save(project);

        Credential credential = new Credential();
        credential.setUserName("dbUser");
        credential.setPassword("pwd");
        credential.setProject(project);
        credential.setCreatedBy("rama");

        credentialRepository.save(credential);

        List<Credential> result =
                credentialRepository.findByProjectDepartmentDepartmentId(dept.getDepartmentId());

        assertEquals(1, result.size());
    }

    @Test
    void shouldFindCredentialsByProjectProjectId() {

        // Arrange
        Department dept = new Department(null, "IT");
        departmentRepository.save(dept);

        Project project = new Project();
        project.setProjectName("Billing");
        project.setDepartment(dept);
        projectRepository.save(project);

        Credential credential = new Credential();
        credential.setUserName("admin");
        credential.setPassword("secret");
        credential.setProject(project);
        credential.setCreatedBy("rama");

        credentialRepository.save(credential);

        // Act
        List<Credential> result =
                credentialRepository.findByProjectProjectId(project.getProjectId());

        // Assert
        assertEquals(1, result.size());
        assertEquals("admin", result.get(0).getUserName());
    }
}
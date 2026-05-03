package com.example.strongsecure.Project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;
@EnableJpaRepositories
public interface ProjectRepository extends JpaRepository<Project,Long> {
    List<Project> findByDepartmentDepartmentId(Long departmentId);
}

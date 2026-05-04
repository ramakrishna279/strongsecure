package com.example.strongsecure.Credentials;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CredentialRepository extends JpaRepository<Credential,Long> {

    List<Credential> findByProjectProjectId(Long projectId);

    List<Credential> findByProjectDepartmentDepartmentId(Long departmentId);
}

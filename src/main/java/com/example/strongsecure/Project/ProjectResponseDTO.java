package com.example.strongsecure.Project;

import jakarta.persistence.GeneratedValue;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class ProjectResponseDTO {
    private Long projectId;
    private String projectName;
    private String departmentName;
}

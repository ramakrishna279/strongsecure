package com.example.strongsecure.Credentials;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CredentialRequestDTO {

    private String userName;
    private String password;
    private String url;
    private String hostName;
    private Long projectId;
    private String createdBy;
}
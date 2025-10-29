package com.auth.auth_server.model;

import lombok.Data;

@Data
public class AuthRequest {
     private String email;
    private String password;

}

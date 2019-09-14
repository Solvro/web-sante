package kn.solvro.papuaadmin.api.models;

import lombok.Data;

@Data
public class AuthenticationRequest {
    private String username;
    private String password;
}

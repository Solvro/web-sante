package kn.solvro.papuaadmin.domain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class UserDomain {

    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String password;
    private List<String> roles;
    private boolean deactivated;
    private boolean firstLogin;
}

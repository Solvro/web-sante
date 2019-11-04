package kn.solvro.papuaadmin.api.models.requests;

import kn.solvro.papuaadmin.domain.models.UserDomain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class UserRequest {

    private String username;
    private String firstName;
    private String lastName;

    public UserDomain toDomain(){
        return UserDomain.builder()
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .roles(List.of("USER"))
                .deactivated(false)
                .build();
    }
}

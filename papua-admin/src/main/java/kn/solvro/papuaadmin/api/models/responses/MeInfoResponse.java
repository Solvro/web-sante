package kn.solvro.papuaadmin.api.models.responses;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MeInfoResponse {
    private String username;
    private List<String> roles;
}

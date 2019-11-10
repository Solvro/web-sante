package kn.solvro.papuaadmin.api.models.responses;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TokenResponse {
    private String username;
    private String accessToken;
    private String refreshToken;
}

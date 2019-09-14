package kn.solvro.papuaadmin.security.jwt;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Configuration
@ConfigurationProperties("security.jwt.token")
@Data
public class JwtProperties {
    private String secretKey;
    private Long expirationLength;
}

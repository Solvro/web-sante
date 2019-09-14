package kn.solvro.papuaadmin.security.jwt;

import static io.jsonwebtoken.SignatureAlgorithm.HS256;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import kn.solvro.papuaadmin.security.InvalidJwtAuthenticationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtTokenProvider {
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";
    private static final String CLAIMS_ROLES_KEY = "roles";
    private static final String INVALID_TOKEN_MESSAGE = "Expired or invalid JWT token";
    private static final int BEARER_PREFIX_LENGTH = 7;

    private final JwtProperties jwtProperties;
    private final UserDetailsService userDetailsService;

    private String secretKey;

    @PostConstruct
    protected void init() {
        secretKey = Base64.getEncoder().encodeToString(jwtProperties.getSecretKey().getBytes());
    }

    public String createToken(String username, List<String> roles) {
        var claims = Jwts.claims().setSubject(username);
        claims.put(CLAIMS_ROLES_KEY, roles);
        var now = new Date();
        var due = new Date(now.getTime() + jwtProperties.getExpirationLength());

        return Jwts.builder()
            .setClaims(claims)
            .setIssuedAt(now)
            .setExpiration(due)
            .signWith(HS256, secretKey)
            .compact();
    }

    public Authentication getAuthentication(String token) {
        var userDetails = userDetailsService.loadUserByUsername(getUsername(token));

        return new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());
    }

    public String getUsername(String token) {
        return Jwts.parser()
            .setSigningKey(secretKey)
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    }

    public String resolveToken(HttpServletRequest request) {
        var authHeader = request.getHeader(AUTHORIZATION_HEADER);

        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            return authHeader.substring(BEARER_PREFIX_LENGTH);
        }
        return null;
    }

    public Boolean validateToken(String token) throws InvalidJwtAuthenticationException {
        try {
            var now = new Date();
            return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration()
                .after(now);
        } catch (JwtException | IllegalArgumentException e) {
            log.debug("token " + token + " invalid");
            throw new InvalidJwtAuthenticationException(INVALID_TOKEN_MESSAGE);
        }
    }
}

package kn.solvro.papuaadmin.security.jwt;

import static io.jsonwebtoken.SignatureAlgorithm.HS256;

import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Value;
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
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtTokenProvider {
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";
    private static final String CLAIMS_ROLES_KEY = "roles";
    private static final int BEARER_PREFIX_LENGTH = 7;
    private static final String CLAIMS_REFRESH_KEY = "refresh_key";
    private static final String REFRESH_VALUE = "refresh_value";


    private final JwtProperties jwtProperties;
    private final UserDetailsService userDetailsService;

    private String secretKey;

    @Value("${security.jwt.token.expiration-length-refresh}")
    private Long expirationLengthRefresh;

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

    public String createRefresh(String email, List<String> roles){
        Claims claims = Jwts.claims().setSubject(email);
        claims.put(CLAIMS_ROLES_KEY, roles);
        claims.put(CLAIMS_REFRESH_KEY, REFRESH_VALUE);
        Date now = new Date();
        Date due = new Date(now.getTime() + expirationLengthRefresh);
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

    public Boolean validateToken(String token) {
        try {
            var now = new Date();
            return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration()
                .after(now) && !isRefresh(token);
        } catch (JwtException | IllegalArgumentException e) {
            System.out.println("token " + token + " invalid");
            return false;
        }
    }

    public Date getExpireDate(String token){
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
    }

    public Boolean isRefresh(String token){
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody().containsKey(CLAIMS_REFRESH_KEY) &&
                Jwts.parser()
                        .setSigningKey(secretKey)
                        .parseClaimsJws(token)
                        .getBody()
                        .getExpiration()
                        .after(new Date());
    }
}

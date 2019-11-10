package kn.solvro.papuaadmin.api;

import kn.solvro.papuaadmin.api.models.requests.RefreshTokenRequest;
import kn.solvro.papuaadmin.api.models.responses.TokenResponse;
import kn.solvro.papuaadmin.domain.UserDetailsStorage;
import kn.solvro.papuaadmin.domain.UserDomainService;
import kn.solvro.papuaadmin.domain.exception.BadRequestException;
import kn.solvro.papuaadmin.domain.exception.UnauthenticatedException;
import kn.solvro.papuaadmin.domain.models.UserDomain;
import kn.solvro.papuaadmin.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;

import java.util.ArrayList;
import java.util.stream.Collectors;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping("/refresh")
@Slf4j
@RequiredArgsConstructor
public class RefreshTokenController {

    private final JwtTokenProvider jwtTokenProvider;

    private final UserDetailsStorage userDetailsStorage;

    private final UserDomainService userDomainService;

    private static final String UNAUTHENTICATED = "User unauthenticated";

    private static final String WRONG_TOKEN = "This is not a refresh token";

    @PostMapping(consumes=APPLICATION_JSON_VALUE, produces=APPLICATION_JSON_VALUE)
    public TokenResponse getTokens(Authentication auth, HttpServletResponse response, @RequestBody RefreshTokenRequest refreshTokenOld) throws
            UnauthenticatedException{
        if(auth != null){
            UserDomain user = userDomainService.findByUsername(auth.getName());
            if(!user.getRoles().contains("ADMIN") && !user.getRoles().contains("USER"))
                throw new UnauthenticatedException(UNAUTHENTICATED);
            if(!refreshTokenOld.getRefreshToken().isEmpty() && jwtTokenProvider.isRefresh(refreshTokenOld.getRefreshToken())){
                String email = auth.getName();
                UserDetails userDetails = userDetailsStorage.findByUsername(email);
                ArrayList<String> userRoles = (ArrayList<String>) userDetails.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toList());
                String token = jwtTokenProvider.createToken(email, userRoles);
                String refreshToken = jwtTokenProvider.createRefresh(email, userRoles);
                response.setHeader("Authorization", "Bearer " + token);
                return new TokenResponse(userDetails.getUsername(), token, refreshToken);
            }
            throw new BadRequestException(WRONG_TOKEN);
        }
        throw new UnauthenticatedException(UNAUTHENTICATED);
    }
}


package kn.solvro.papuaadmin.api;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

import kn.solvro.papuaadmin.api.models.AuthenticationRequest;
import kn.solvro.papuaadmin.api.models.MeInfoResponse;
import kn.solvro.papuaadmin.api.models.TokenResponse;
import kn.solvro.papuaadmin.domain.UserDetailsStorage;
import kn.solvro.papuaadmin.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthEndpoints {
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserDetailsStorage userDetailsStorage; // TODO change

    @PostMapping("/signin")
    public TokenResponse signIn(@RequestBody AuthenticationRequest authenticationRequest) {
        var username = authenticationRequest.getUsername();
        var password = authenticationRequest.getPassword();

        var authentication = new UsernamePasswordAuthenticationToken(username, password);
        authenticationManager.authenticate(authentication);

        var userDetails = userDetailsStorage.findByUsername(username);
        var userRoles = userDetails.getAuthorities()
            .stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.toList());
        var token = jwtTokenProvider.createToken(username, userRoles);
        return new TokenResponse(username, token);
    }

    @GetMapping("/me")
    public MeInfoResponse me(@AuthenticationPrincipal UserDetails userDetails) {
        var authorities = userDetails.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .collect(Collectors.toList());

        return new MeInfoResponse(userDetails.getUsername(), authorities);
    }
}

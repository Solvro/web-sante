package kn.solvro.papuaadmin.security.jwt;

import kn.solvro.papuaadmin.domain.JWTBlackListService;
import org.springframework.security.config.annotation.SecurityConfigurerAdapter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtConfigurer extends SecurityConfigurerAdapter<DefaultSecurityFilterChain, HttpSecurity> {
    private final JwtTokenProvider jwtTokenProvider;
    private final JWTBlackListService jwtBlackListService;

    @Override
    public void configure(HttpSecurity builder) {
        builder.addFilterBefore(
            new JwtTokenFilter(jwtTokenProvider, jwtBlackListService),
            UsernamePasswordAuthenticationFilter.class
        );
    }
}

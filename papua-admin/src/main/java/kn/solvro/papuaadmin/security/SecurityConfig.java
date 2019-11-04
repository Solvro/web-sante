package kn.solvro.papuaadmin.security;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

import kn.solvro.papuaadmin.domain.JWTBlackListService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import kn.solvro.papuaadmin.security.jwt.JwtConfigurer;
import kn.solvro.papuaadmin.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    private final JwtTokenProvider jwtTokenProvider;
    private final JWTBlackListService jwtBlackListService;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .httpBasic().disable()
            .csrf().disable()
            .sessionManagement().sessionCreationPolicy(STATELESS)
            .and()
            .authorizeRequests()
                .antMatchers("/", "/static/**").permitAll()
                .antMatchers("/auth/signin/**", "/user/signup").permitAll()
                .antMatchers("/user/reset/").access("hasRole('ROLE_ADMIN') or hasRole('ROLE_USER')")
                .antMatchers("/user/generate/").access("hasRole('ROLE_ADMIN')")
            .and()
            .apply(new JwtConfigurer(jwtTokenProvider, jwtBlackListService));
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

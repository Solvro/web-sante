package kn.solvro.papuaadmin.security;

import kn.solvro.papuaadmin.domain.JWTBlackListService;
import kn.solvro.papuaadmin.security.jwt.JwtConfigurer;
import kn.solvro.papuaadmin.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    private static final String ADMIN = "ADMIN";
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
                .antMatchers("/auth/signin").permitAll()
                .antMatchers("/auth/me", "/refresh", "/survey/upload", "/user/reset").authenticated()
                .antMatchers("/user/generate").hasRole(ADMIN)
                .antMatchers("/user/signup").hasRole(ADMIN)
                .and()
                .exceptionHandling()
                .authenticationEntryPoint(new UnauthorizedAuthenticationEntryPoint())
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

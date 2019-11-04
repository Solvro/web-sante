package kn.solvro.papuaadmin.security.jwt;

import kn.solvro.papuaadmin.domain.JWTBlackListService;
import kn.solvro.papuaadmin.security.InvalidJwtAuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtTokenFilter extends GenericFilterBean {
    private final JwtTokenProvider jwtTokenProvider;
    private final JWTBlackListService jwtBlackListService;

    @Override
    public void doFilter(
        ServletRequest request,
        ServletResponse response,
        FilterChain chain
    ) throws IOException, ServletException{
        if (request instanceof HttpServletRequest) {
            var token = jwtTokenProvider.resolveToken((HttpServletRequest) request);
            if (token != null) {
                var isValid = jwtTokenProvider.validateToken(token) && !jwtBlackListService.existsByToken(token);
                if (isValid) {
                    var authentication = jwtTokenProvider.getAuthentication(token);
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }
        chain.doFilter(request, response);
    }
}

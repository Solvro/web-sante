package kn.solvro.papuaadmin.security

import io.jsonwebtoken.JwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm.HS256
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.config.annotation.SecurityConfigurerAdapter
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.core.Authentication
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.web.DefaultSecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
import org.springframework.stereotype.Component
import org.springframework.web.filter.GenericFilterBean
import java.util.Base64
import java.util.Date
import javax.servlet.FilterChain
import javax.servlet.ServletRequest
import javax.servlet.ServletResponse
import javax.servlet.http.HttpServletRequest

class JwtConfigurer(
    private val jwtTokenProvider: JwtTokenProvider
) : SecurityConfigurerAdapter<DefaultSecurityFilterChain, HttpSecurity>() {
    override fun configure(builder: HttpSecurity) =
        JwtTokenFilter(jwtTokenProvider)
            .let { builder.addFilterBefore(it, UsernamePasswordAuthenticationFilter::class.java) }
            .let { Unit }
}

class JwtTokenFilter(
    private val jwtTokenProvider: JwtTokenProvider
) : GenericFilterBean() {
    override fun doFilter(request: ServletRequest, response: ServletResponse, chain: FilterChain) {
        request
            .takeIf { it is HttpServletRequest }
            ?.let { jwtTokenProvider.resolveToken(it as HttpServletRequest) }
            ?.takeIf(jwtTokenProvider::validateToken)
            ?.let(jwtTokenProvider::getAuthentication)
            ?.let { SecurityContextHolder.getContext().authentication = it }

        chain.doFilter(request, response)
    }
}

@Component
class JwtTokenProvider(
    @Value("\${security.jwt.token.secret-key}")
    secretKeyValue: String,
    @Value("\${security.jwt.token.expire-length}")
    private val expirationLength: Long,
    private val userDetailsService: UserDetailsService
) {
    private val secretKey: String = Base64.getEncoder()
        .encodeToString(secretKeyValue.toByteArray())

    fun createToken(username: String, roles: List<String>): String =
        Jwts.claims()
            .setSubject(username)
            .also { it.put("roles", roles) }
            .let {
                val now = Date()
                val due = Date(now.time + expirationLength)
                Jwts.builder()
                    .setClaims(it)
                    .setIssuedAt(now)
                    .setExpiration(due)
                    .signWith(HS256, secretKey)
                    .compact()
            }

    fun getAuthentication(token: String): Authentication {
        val userDetails =
            userDetailsService.loadUserByUsername(getUsername(token))

        return UsernamePasswordAuthenticationToken(
            userDetails,
            "",
            userDetails.authorities
        )
    }

    fun getUsername(token: String): String =
        Jwts.parser()
            .setSigningKey(secretKey)
            .parseClaimsJws(token)
            .body
            .subject

    fun resolveToken(request: HttpServletRequest): String? =
        request.getHeader("Authorization")
            ?.takeIf { it.startsWith("Bearer ") }
            ?.let { it.substring(7, it.length) }

    fun validateToken(token: String): Boolean =
        try {
            Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .body
                .expiration
                .after(Date())
        } catch (e: Exception) {
            when (e) {
                is JwtException             -> throw InvalidJwtAuthenticationException("Expired or invalid JWT token")
                is IllegalArgumentException -> throw InvalidJwtAuthenticationException("Expired or invalid JWT token")
                else                        -> throw e
            }
        }
}

class InvalidJwtAuthenticationException(message: String) : RuntimeException(message)

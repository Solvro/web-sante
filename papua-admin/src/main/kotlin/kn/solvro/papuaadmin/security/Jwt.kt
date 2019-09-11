package kn.solvro.papuaadmin.security

import io.jsonwebtoken.Claims
import io.jsonwebtoken.JwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm.HS256
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.config.annotation.SecurityConfigurerAdapter
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.core.Authentication
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.UserDetails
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

typealias Token = String

class JwtConfigurer(
    private val jwtTokenProvider: JwtTokenProvider
) : SecurityConfigurerAdapter<DefaultSecurityFilterChain, HttpSecurity>() {
    override fun configure(builder: HttpSecurity) =
        builder.addJwtFilter(JwtTokenFilter(jwtTokenProvider))
}

class JwtTokenFilter(
    private val jwtTokenProvider: JwtTokenProvider
) : GenericFilterBean() {
    override fun doFilter(request: ServletRequest, response: ServletResponse, chain: FilterChain) =
        request
            .toAuthenticationWithProvider(jwtTokenProvider)
            ?.setInContext()
            .let { chain.doFilter(request, response) }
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

    fun createToken(username: String, roles: List<String>): Token =
        Jwts.claims()
            .setSubject(username)
            .withRoles(roles)
            .build(secretKey, expirationLength)

    fun getAuthentication(token: Token): Authentication =
        userDetailsService
            .loadUserByUsername(getUsername(token))
            .toAuthentication()

    fun getUsername(token: Token): String =
        Jwts.parser()
            .setSigningKey(secretKey)
            .parseClaimsJws(token)
            .body
            .subject

    fun resolveToken(request: HttpServletRequest): Token? =
        request.getHeader("Authorization")
            ?.filterIsBearer()
            ?.toToken()

    fun validateToken(token: Token): Boolean =
        try {
            token.isValidWithKey(secretKey)
        } catch (e: Exception) {
            when (e) {
                is JwtException             -> throw InvalidJwtAuthenticationException("Expired or invalid JWT token")
                is IllegalArgumentException -> throw InvalidJwtAuthenticationException("Expired or invalid JWT token")
                else                        -> throw e
            }
        }
}

class InvalidJwtAuthenticationException(message: String) : RuntimeException(message)

private fun Authentication.setInContext() {
    SecurityContextHolder.getContext().authentication = this
}

private fun ServletRequest.filterIsHttpRequest() =
    this.takeIf { this is HttpServletRequest }

private fun ServletRequest.toAuthenticationWithProvider(jwtTokenProvider: JwtTokenProvider) =
    this.filterIsHttpRequest()
        ?.let { jwtTokenProvider.resolveToken(it as HttpServletRequest) }
        ?.takeIf(jwtTokenProvider::validateToken)
        ?.let(jwtTokenProvider::getAuthentication)

private fun HttpSecurity.addJwtFilter(filter: JwtTokenFilter) {
    this.addFilterBefore(filter, UsernamePasswordAuthenticationFilter::class.java)
}

private fun Claims.withRoles(roles: List<String>): Claims {
    this.put("roles", roles)
    return this
}

private fun UserDetails.toAuthentication() =
    UsernamePasswordAuthenticationToken(this, "", this.authorities)

private fun String.filterIsBearer() = this.takeIf { this.startsWith("Bearer ") }

private fun String.toToken(): Token = this.substring(7, this.length)

private fun Claims.build(secretKey: String, expirationLength: Long): Token {
    val now = Date()
    val due = Date(now.time + expirationLength)
    return Jwts.builder()
        .setClaims(this)
        .setIssuedAt(now)
        .setExpiration(due)
        .signWith(HS256, secretKey)
        .compact()
}

private fun Token.isValidWithKey(secretKey: String) =
    Jwts.parser()
        .setSigningKey(secretKey)
        .parseClaimsJws(this)
        .body
        .expiration
        .after(Date())

package kn.solvro.papuaadmin.api

import kn.solvro.papuaadmin.logger
import kn.solvro.papuaadmin.security.JwtTokenProvider
import kn.solvro.papuaadmin.security.UserDetailsStorage
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthEndpoints(
    private val authenticationManager: AuthenticationManager,
    private val jwtTokenProvider: JwtTokenProvider,
    private val userDetailsStorage: UserDetailsStorage // TODO change
) {
    private val logger by logger()

    @PostMapping("/signin")
    fun signIn(
        @RequestBody authenticationRequest: AuthenticationRequest
    ): TokenResponse =
        authenticationRequest
            .also { logger.debug("hir") }
            .let { UsernamePasswordAuthenticationToken(it.username, it.password) }
            .let { authenticationManager.authenticate(it) }
            .let { authenticationRequest.username }
            .let { it to userDetailsStorage.findByUsername(it) }
            .let { it.first to jwtTokenProvider.createToken(it.first, it.second.roles) }
            .let { TokenResponse(it.first, it.second) }

    @GetMapping("/me")
    fun me(
        @AuthenticationPrincipal userDetails: UserDetails
    ) : MeInfoResponse =
        userDetails
            .authorities
            .map { it.authority }
            .let { MeInfoResponse(userDetails.username, it) }
}

data class AuthenticationRequest(
    val username: String,
    val password: String
)

data class TokenResponse(
    val username: String,
    val accessToken: String
)

data class MeInfoResponse(
    val username: String,
    val roles: List<String>
)
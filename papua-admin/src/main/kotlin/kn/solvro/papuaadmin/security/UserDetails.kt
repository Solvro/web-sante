package kn.solvro.papuaadmin.security

import kn.solvro.papuaadmin.external.JpaUserEntityRepository
import kn.solvro.papuaadmin.external.UserEntity
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class CustomUserDetailsService(
    private val userRepository: UserDetailsStorage
) : UserDetailsService {
    override fun loadUserByUsername(username: String) =
        userRepository.findByUsername(username)
}

@Service
class UserDetailsStorage(
    private val userRepository : JpaUserEntityRepository
) {
    fun findByUsername(username: String): UserEntity =
        userRepository.findByUsernameVal(username)
            .orElseThrow { UsernameNotFoundException("Username: $username not found") }

    fun save(userEntity: UserEntity): UserEntity =
        userRepository.save(userEntity)
}
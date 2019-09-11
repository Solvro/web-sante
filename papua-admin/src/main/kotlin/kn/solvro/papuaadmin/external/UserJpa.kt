package kn.solvro.papuaadmin.external

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Repository
import java.util.Optional
import javax.persistence.ElementCollection
import javax.persistence.Entity
import javax.persistence.FetchType.EAGER
import javax.persistence.GeneratedValue
import javax.persistence.GenerationType.AUTO
import javax.persistence.Id
import javax.persistence.Table

@Repository
interface JpaUserEntityRepository : JpaRepository<UserEntity, Long> {
    fun findByUsernameVal(username: String): Optional<UserEntity>
}

@Entity
@Table(name = "users")
data class UserEntity(
    @Id @GeneratedValue(strategy = AUTO) val id: Long = 0,
    val usernameVal: String,
    val passwordVal: String,
    @ElementCollection(fetch = EAGER) val roles: List<String>
) : UserDetails {
    override fun getUsername() = usernameVal

    override fun getPassword() = passwordVal

    override fun getAuthorities(): MutableCollection<out GrantedAuthority> =
        roles.map(::SimpleGrantedAuthority)
            .toMutableList()

    override fun isEnabled() = true

    override fun isCredentialsNonExpired() = true

    override fun isAccountNonExpired() = true

    override fun isAccountNonLocked() = true
}
package kn.solvro.papuaadmin.external.models;

import static javax.persistence.FetchType.EAGER;
import static javax.persistence.GenerationType.AUTO;

import kn.solvro.papuaadmin.domain.models.UserDomain;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Wither;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserEntity implements UserDetails {
    @Id
    @Builder.Default
    @GeneratedValue(strategy = AUTO)
    private Long id = 0L;
    private String username;
    private String firstName;
    private String lastName;
    @Wither
    private String password;
    @Wither
    private boolean deactivated;
    @ElementCollection(fetch = EAGER)
    @Wither
    @Column(name = "user_roles")
    private List<String> roles;
    private boolean firstLogin;

    public UserEntity(String username, String password, List<String> roles) {
        this.username = username;
        this.password = password;
        this.roles = roles;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles.stream()
            .map(SimpleGrantedAuthority::new)
            .collect(Collectors.toList());
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return !deactivated;
    }

    public UserDomain toDomain(){
        return UserDomain.builder()
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .password(password)
                .roles(roles)
                .deactivated(deactivated)
                .firstLogin(firstLogin)
                .build();
    }

    public static UserEntity fromDomain(UserDomain userDomain){
        return UserEntity.builder()
                .username(userDomain.getUsername())
                .firstName(userDomain.getFirstName())
                .lastName(userDomain.getLastName())
                .password(userDomain.getPassword())
                .roles(userDomain.getRoles())
                .deactivated(userDomain.isDeactivated())
                .firstLogin(userDomain.isFirstLogin())
                .build();
    }
}

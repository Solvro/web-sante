package kn.solvro.papuaadmin.external;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import kn.solvro.papuaadmin.domain.UserDetailsRepository;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class JpaUserDetailsRepository implements UserDetailsRepository {
    private final JpaUserEntityRepository userRepository;

    public UserDetails findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}

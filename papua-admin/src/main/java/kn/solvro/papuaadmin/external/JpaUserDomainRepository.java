package kn.solvro.papuaadmin.external;

import kn.solvro.papuaadmin.domain.models.UserDomain;
import kn.solvro.papuaadmin.domain.UserDomainRepository;
import kn.solvro.papuaadmin.external.models.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import static kn.solvro.papuaadmin.external.models.UserEntity.fromDomain;

@Repository
@RequiredArgsConstructor
public class JpaUserDomainRepository implements UserDomainRepository {

    private final JpaUserEntityRepository userRepository;

    @Override
    public UserDomain create(UserDomain userDomain){
        return userRepository.save(fromDomain(userDomain)).toDomain();
    }

    @Override
    public boolean existByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public Optional<UserDomain> findByUsername(String username) {
        UserDomain userDomain = findByUsernameOrThrow(username).toDomain();
        return Optional.of(userDomain);
    }

    @Override
    public UserDomain update(UserDomain userDomain) {
        UserEntity userEntity = fromDomain(userDomain);

        String username = userDomain.getUsername();
        Long id = findByUsernameOrThrow(username).getId();

        userEntity.setId(id);
        return userRepository.save(userEntity).toDomain();
    }

    private UserEntity findByUsernameOrThrow(String username){
        return userRepository.findByUsername(username).orElseThrow(
                () -> new UsernameNotFoundException("User " + username + " not found")
        );
    }
}

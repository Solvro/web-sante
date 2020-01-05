package kn.solvro.papuaadmin;

import kn.solvro.papuaadmin.external.JpaUserEntityRepository;
import kn.solvro.papuaadmin.external.models.UserEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class UsersDetailsInitializer implements CommandLineRunner {
    private static final String USER_USERNAME = "user";
    private static final String ADMIN_USERNAME = "admin";

    private final JpaUserEntityRepository jpaUserEntityRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        var firstUserEntity = new UserEntity(
            USER_USERNAME,
            passwordEncoder.encode("password"),
            List.of("USER")
        );

        if(!jpaUserEntityRepository.existsByUsername(USER_USERNAME))
            jpaUserEntityRepository.save(firstUserEntity);

        var secondUserEntity = new UserEntity(
            ADMIN_USERNAME,
            passwordEncoder.encode("password"),
            List.of("ADMIN", "USER")
        );

        if(!jpaUserEntityRepository.existsByUsername(ADMIN_USERNAME))
            jpaUserEntityRepository.save(secondUserEntity);

        log.debug("Added user and admin");
    }
}

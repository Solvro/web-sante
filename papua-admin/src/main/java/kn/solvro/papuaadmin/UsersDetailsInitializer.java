package kn.solvro.papuaadmin;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

import kn.solvro.papuaadmin.external.JpaUserEntityRepository;
import kn.solvro.papuaadmin.external.models.UserEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class UsersDetailsInitializer implements CommandLineRunner {
    private final JpaUserEntityRepository jpaUserEntityRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        var firstUserEntity = new UserEntity(
            "user",
            passwordEncoder.encode("password"),
            List.of("USER")
        );
        jpaUserEntityRepository.save(firstUserEntity);

        var secondUserEntity = new UserEntity(
            "admin",
            passwordEncoder.encode("password"),
            List.of("USER", "ADMIN")
        );
        jpaUserEntityRepository.save(secondUserEntity);

        log.debug("Added user and admin");
    }
}

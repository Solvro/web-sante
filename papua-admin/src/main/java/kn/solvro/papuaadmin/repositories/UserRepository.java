package kn.solvro.papuaadmin.repositories;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

import kn.solvro.papuaadmin.model.User;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}

package kn.solvro.papuaadmin.domain;

import kn.solvro.papuaadmin.domain.models.UserDomain;

import java.util.Optional;

public interface UserDomainRepository {
    UserDomain create(UserDomain userDomain);
    boolean existByUsername(String username);
    Optional<UserDomain> findByUsername(String username);
    UserDomain update(UserDomain userDomain);
}

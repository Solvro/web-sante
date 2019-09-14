package kn.solvro.papuaadmin.domain;

import org.springframework.security.core.userdetails.UserDetails;

public interface UserDetailsRepository {
    UserDetails findByUsername(String username);
}

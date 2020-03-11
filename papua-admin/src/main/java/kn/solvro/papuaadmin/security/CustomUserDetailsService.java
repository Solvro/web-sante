package kn.solvro.papuaadmin.security;

import kn.solvro.papuaadmin.domain.UserDetailsStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserDetailsStorage userDetailsStorage;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        return userDetailsStorage.findByUsername(username);
    }
}

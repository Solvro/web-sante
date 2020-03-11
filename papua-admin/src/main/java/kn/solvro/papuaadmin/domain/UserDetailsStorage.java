package kn.solvro.papuaadmin.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserDetailsStorage {
    private final UserDetailsRepository userDetailsRepository;

    public UserDetails findByUsername(String username) throws UsernameNotFoundException {
        var userDetails = userDetailsRepository.findByUsername(username);
        if (userDetails == null) {
            log.debug("UserDetails for " + username + " not found");
            throw new UsernameNotFoundException("User with username: " + username + " not found");
        }
        return userDetails;
    }
}

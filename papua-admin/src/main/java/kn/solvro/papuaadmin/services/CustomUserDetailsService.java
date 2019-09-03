package kn.solvro.papuaadmin.services;

import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserService userService;

    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = userService.findUser(username);

        return User
            .builder()
            .username(user.getUsername())
            .password(passwordEncoder().encode(user.getPassword()))
            .roles(user.getRoles().toArray(new String[] {}))
            .accountExpired(user.isDeactivated())
            .accountLocked(user.isDeactivated())
            .credentialsExpired(user.isDeactivated())
            .disabled(user.isDeactivated())
            .build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

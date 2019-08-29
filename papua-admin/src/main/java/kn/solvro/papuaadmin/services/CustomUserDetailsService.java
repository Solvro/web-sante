package kn.solvro.papuaadmin.services;

import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserService userService;

    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        kn.solvro.papuaadmin.model.User user = userService.findUser(username);

        List<GrantedAuthority> list =  AuthorityUtils.createAuthorityList(
                user.getRoles()
                        .stream()
                        .map(r -> "ROLE_" + r.getName().toUpperCase())
                        .collect(Collectors.toList())
                        .toArray(new String[]{}));

        return User
                .builder()
                .username(user.getUsername())
                .password(passwordEncoder().encode(user.getPassword()))
                .authorities(list)
                .accountExpired(user.isDeactivated())
                .accountLocked(user.isDeactivated())
                .credentialsExpired(user.isDeactivated())
                .disabled(user.isDeactivated())
                .build();
    }
}

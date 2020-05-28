package kn.solvro.papuaadmin.domain;

import kn.solvro.papuaadmin.api.models.requests.UserRequest;
import kn.solvro.papuaadmin.domain.exception.BadUsernameOrPasswordException;
import kn.solvro.papuaadmin.domain.exception.EmptyFirstNameOrLastNameException;
import kn.solvro.papuaadmin.domain.exception.UsernameIsTakenException;
import kn.solvro.papuaadmin.domain.models.UserDomain;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserDomainService {

    private final UserDomainRepository userDomainRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDomain create(UserRequest userRequest, String password) throws UsernameIsTakenException, EmptyFirstNameOrLastNameException {
        String username = userRequest.getUsername();
        if(userDomainRepository.existByUsername(username))
            throw new UsernameIsTakenException("This username already exist: " + username);

        if(userRequest.getFirstName().equals("") || userRequest.getLastName().equals(""))
            throw new EmptyFirstNameOrLastNameException();

        String encodedPass = passwordEncoder.encode(password);

        UserDomain userDomain = userRequest.toDomain();
        userDomain.setPassword(encodedPass);
        userDomain.setFirstLogin(true);
        return userDomainRepository.create(userDomain);
    }

    public UserDomain findByUsername(String username){
        Optional<UserDomain> userDomainOptional = userDomainRepository.findByUsername(username);
        return userDomainOptional.orElse(null);
    }

    public void resetPassword(String newPass, String username){
        try{
            UserDomain userDomain = findByUsername(username);

            String encodedNewPass = passwordEncoder.encode(newPass);
            userDomain.setPassword(encodedNewPass);

            userDomainRepository.update(userDomain);
        } catch (UsernameNotFoundException e) {
            throw new BadUsernameOrPasswordException("Username not found: " + username);
        }

    }
}

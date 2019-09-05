package kn.solvro.papuaadmin.services;

import kn.solvro.papuaadmin.model.User;
import kn.solvro.papuaadmin.repositories.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findUser(String username){
        return userRepository
            .findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("There is not user with username: " + username));
    }

    public void saveUser(User user){
        if(!userRepository.existsByUsername(user.getUsername()))
            userRepository.save(user);
    }
}

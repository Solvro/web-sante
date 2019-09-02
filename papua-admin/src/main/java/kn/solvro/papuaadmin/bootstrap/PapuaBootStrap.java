package kn.solvro.papuaadmin.bootstrap;

import kn.solvro.papuaadmin.model.Role;
import kn.solvro.papuaadmin.model.User;
import kn.solvro.papuaadmin.services.UserService;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Component
public class PapuaBootStrap implements ApplicationListener<ContextRefreshedEvent> {

    private UserService userService;

    public PapuaBootStrap(UserService userService) {
        this.userService = userService;
    }

    @Override
    @Transactional
    public void onApplicationEvent(ContextRefreshedEvent event) {

        userService.saveUser(User.builder()
                .username("admin")
                .password("admin")
                .deactivated(false)
                .roles(new ArrayList<>(){
                    {
                        add(new Role("admin"));
                    }
                })
                .build());

        userService.saveUser(User.builder()
                .username("user")
                .password("user")
                .deactivated(false)
                .roles(new ArrayList<>(){
                    {
                        add(new Role("user"));
                    }
                })
                .build());
    }
}

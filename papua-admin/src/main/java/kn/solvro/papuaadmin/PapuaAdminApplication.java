package kn.solvro.papuaadmin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PapuaAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(PapuaAdminApplication.class, args);
    }
}

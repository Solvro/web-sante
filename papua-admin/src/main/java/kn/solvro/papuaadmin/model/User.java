package kn.solvro.papuaadmin.model;

import lombok.*;

import javax.persistence.*;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
public class User extends BaseEntity{

    private String username;
    private String password;
    private boolean deactivated;
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Role> roles;

    @Builder
    public User(Long id, String username, String password, boolean deactivated, List<Role> roles) {
        super(id);
        this.username = username;
        this.password = password;
        this.deactivated = deactivated;
        this.roles = roles;
    }
}
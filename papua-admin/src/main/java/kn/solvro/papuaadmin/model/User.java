package kn.solvro.papuaadmin.model;

import java.util.List;

import javax.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Wither;

@Entity
@Table(name = "user_table")
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String name;
    private String surname;
    @Wither
    private String password;
    @Wither
    private boolean deactivated;
    @Wither
    @ElementCollection(fetch = FetchType.EAGER)
    @Column(name = "user_roles")
    private List<String> roles;
}
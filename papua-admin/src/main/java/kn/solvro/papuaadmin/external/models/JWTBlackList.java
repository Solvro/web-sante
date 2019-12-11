package kn.solvro.papuaadmin.external.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "blacklist")
public class JWTBlackList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long blackListId;
    private String token;
    private Long expireTime;

    public JWTBlackList(String token, Long expireTime){
        this.token = token;
        this.expireTime = expireTime;
    }
}

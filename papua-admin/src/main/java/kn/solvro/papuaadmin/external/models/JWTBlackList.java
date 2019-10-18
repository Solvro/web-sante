package kn.solvro.papuaadmin.external.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JWTBlackList {

    @Id
    private String token;
    private Long expireTime;
}

package kn.solvro.papuaadmin.external;

import kn.solvro.papuaadmin.external.models.JWTBlackList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaJWTBlackListRepository extends JpaRepository<JWTBlackList, String> {

    boolean existsByToken(String s);
    List<JWTBlackList> findAllByExpireTimeBefore(Long data);
}

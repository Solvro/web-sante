package kn.solvro.papuaadmin.domain;

import kn.solvro.papuaadmin.external.models.JWTBlackList;

import java.util.List;

public interface JWTBlackListRepository {

    List<JWTBlackList> findAllByExpireTimeBefore(Long data);
    void deleteAll(Iterable<? extends JWTBlackList> entities);
    boolean existsByToken(String s);
    JWTBlackList save(JWTBlackList jwtBlackList);
}

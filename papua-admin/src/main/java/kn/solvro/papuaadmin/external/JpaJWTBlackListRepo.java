package kn.solvro.papuaadmin.external;

import kn.solvro.papuaadmin.domain.JWTBlackListRepository;
import kn.solvro.papuaadmin.external.models.JWTBlackList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaJWTBlackListRepo implements JWTBlackListRepository {

    private final JpaJWTBlackListRepository jpaJWTBlackListRepository;

    @Override
    public List<JWTBlackList> findAllByExpireTimeBefore(Long data) {
        return jpaJWTBlackListRepository.findAllByExpireTimeBefore(data);
    }

    @Override
    public void deleteAll(Iterable<? extends JWTBlackList> entities) {
        jpaJWTBlackListRepository.deleteAll(entities);
    }

    @Override
    public boolean existsByToken(String s) {
        return jpaJWTBlackListRepository.existsByToken(s);
    }

    @Override
    public JWTBlackList save(JWTBlackList jwtBlackList) {
        return jpaJWTBlackListRepository.save(jwtBlackList);
    }
}

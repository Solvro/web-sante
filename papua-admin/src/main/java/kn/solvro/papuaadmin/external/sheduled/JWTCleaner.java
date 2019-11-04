package kn.solvro.papuaadmin.external.sheduled;

import kn.solvro.papuaadmin.domain.JWTBlackListService;
import kn.solvro.papuaadmin.external.models.JWTBlackList;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class JWTCleaner {

    private final JWTBlackListService jwtBlackListService;

    @Scheduled(fixedDelay = 10000L)
    public void deleteExpiredTokens(){
        Long time = new Date().getTime();
        List<JWTBlackList> jwtBlackLists = jwtBlackListService.findAllByExpireTimeBefore(time);
        jwtBlackListService.deleteAll(jwtBlackLists);
    }
}

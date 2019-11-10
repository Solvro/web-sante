package kn.solvro.papuaadmin.api;

import kn.solvro.papuaadmin.api.models.requests.StringRequest;
import kn.solvro.papuaadmin.api.models.requests.UserRequest;
import kn.solvro.papuaadmin.api.models.responses.StringResponse;
import kn.solvro.papuaadmin.domain.JWTBlackListService;
import kn.solvro.papuaadmin.domain.UserDomainService;
import kn.solvro.papuaadmin.domain.exception.EmptyFirstNameOrLastNameException;
import kn.solvro.papuaadmin.domain.exception.UsernameIsTakenException;
import kn.solvro.papuaadmin.domain.models.UserDomain;
import kn.solvro.papuaadmin.external.models.JWTBlackList;
import kn.solvro.papuaadmin.external.utils.PasswordGenerator;
import kn.solvro.papuaadmin.security.InvalidJwtAuthenticationException;
import kn.solvro.papuaadmin.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.Date;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Slf4j
public class UserEndpoints {

    private final UserDomainService userDomainService;
    private final PasswordGenerator passwordGenerator;
    private final JwtTokenProvider jwtTokenProvider;
    private final JWTBlackListService jwtBlackListService;

    @PostMapping(path = "/signup", consumes = APPLICATION_JSON_VALUE)
    public StringResponse signup(@RequestBody UserRequest userRequest) throws UsernameIsTakenException, EmptyFirstNameOrLastNameException {
        String generatedPass = passwordGenerator.generateRandomPassword(16);

        userDomainService.create(userRequest, generatedPass);
        return new StringResponse(generatedPass);
    }

    @PutMapping(path = "/reset", consumes = APPLICATION_JSON_VALUE)
    public void resetPassword(
            @RequestBody StringRequest newPass,
            Authentication authentication,
            HttpServletResponse response,
            HttpServletRequest request){
        if(authentication != null){

            UserDomain user = userDomainService.findByUsername(authentication.getName());
            if(user.getRoles().contains("ADMIN") || user.getRoles().contains("USER")){
                userDomainService.resetPassword(newPass.getData(), authentication.getName());

                String token = jwtTokenProvider.resolveToken(request);
                Date date = jwtTokenProvider.getExpireDate(token);

                jwtBlackListService.save(new JWTBlackList(token, date.getTime()));

                response.setHeader("Authorization", "");
            }else{
                throw new InvalidJwtAuthenticationException("User not authenticated");
            }
        }else{
            throw new InvalidJwtAuthenticationException("User not authenticated");
        }
    }

    @PutMapping(path = "/generate")
    public StringResponse generatePassword(@RequestBody StringRequest username, Authentication authentication){
        UserDomain user = userDomainService.findByUsername(authentication.getName());
        if(user.getRoles().contains("ADMIN")) {
            String generatedPass = passwordGenerator.generateRandomPassword(16);

            userDomainService.resetPassword(generatedPass, username.getData());
            return new StringResponse(generatedPass);
        }else{
            throw new InvalidJwtAuthenticationException("User not authenticated");
        }
    }
    //TODO Check if it is first login, if it is then reset password
}

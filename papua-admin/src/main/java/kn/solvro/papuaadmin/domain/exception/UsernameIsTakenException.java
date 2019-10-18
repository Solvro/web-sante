package kn.solvro.papuaadmin.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class UsernameIsTakenException extends Exception {

    public UsernameIsTakenException(String message) {
        super(message);
    }
}

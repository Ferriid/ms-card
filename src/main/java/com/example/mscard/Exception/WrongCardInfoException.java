package com.example.mscard.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus (HttpStatus.CONFLICT)
public class WrongCardInfoException extends RuntimeException {
    public WrongCardInfoException() {
        super("Card info is wrong..");
    }
}

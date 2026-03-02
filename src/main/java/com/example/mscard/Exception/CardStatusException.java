package com.example.mscard.Exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FAILED_DEPENDENCY)
public class CardStatusException extends RuntimeException {
    public CardStatusException() {
        super("Card status not active..");
    }
}

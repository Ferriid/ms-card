package com.example.mscard.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class NotEnoughAmountException extends RuntimeException {
    public NotEnoughAmountException() {
        super("Not enough amount in your account..");
    }
}

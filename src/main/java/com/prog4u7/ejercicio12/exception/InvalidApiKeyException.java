package com.prog4u7.ejercicio12.exception;

public class InvalidApiKeyException extends RuntimeException {
    public InvalidApiKeyException() {
        super("API Key invalida o no autorizada");
    }
}

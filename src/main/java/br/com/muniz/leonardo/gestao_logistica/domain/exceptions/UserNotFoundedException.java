package br.com.muniz.leonardo.gestao_logistica.domain.exceptions;

public class UserNotFoundedException extends RuntimeException {
    public UserNotFoundedException(String message) {
        super(message);
    }
}

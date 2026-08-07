package br.com.muniz.leonardo.gestao_logistica.domain.exceptions;

public class DriverAlreadyInactiveException extends RuntimeException {
    public DriverAlreadyInactiveException(String message) {
        super(message);
    }
}

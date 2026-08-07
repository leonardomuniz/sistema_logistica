package br.com.muniz.leonardo.gestao_logistica.domain.exceptions;

public class DriverNotFoundedException extends RuntimeException {
    public DriverNotFoundedException(String message) {
        super(message);
    }
}

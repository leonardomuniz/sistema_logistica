package br.com.muniz.leonardo.gestao_logistica.domain.exceptions;

public class PlateAlreadyExistsException extends RuntimeException {
    public PlateAlreadyExistsException(String message) {
        super(message);
    }
}

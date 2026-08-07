package br.com.muniz.leonardo.gestao_logistica.domain.exceptions;

public class CnhAlreadyExistsException extends RuntimeException {
    public CnhAlreadyExistsException(String message) {
        super(message);
    }
}

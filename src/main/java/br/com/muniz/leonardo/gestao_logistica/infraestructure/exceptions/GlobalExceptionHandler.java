package br.com.muniz.leonardo.gestao_logistica.infraestructure.exceptions;

import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserAlreadyExistsException;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.response.ApiResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.utils.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Object>> handleUserAlreadyExistsException(
            UserAlreadyExistsException ex,
            HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ApiResponse<Object> response = ResponseUtil.error(
                ex.getMessage(),
                "Error already in data base",
                request.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }
}

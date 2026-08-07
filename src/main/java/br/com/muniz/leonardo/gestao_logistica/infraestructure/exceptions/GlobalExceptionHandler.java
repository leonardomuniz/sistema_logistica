package br.com.muniz.leonardo.gestao_logistica.infraestructure.exceptions;

import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.*;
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
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(HttpServletRequest request) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        ApiResponse<Object> response = ResponseUtil.error(
                "Internal Server Error.",
                "Unexpected Error. Try Again latter.",
                request.getRequestURI(),
                status.value()
        );

        return ResponseEntity.status(status).body(response);
    }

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
    };

    @ExceptionHandler(UserNotFoundedException.class)
    public ResponseEntity<ApiResponse<Object>> handleUserNotFoundException(UserNotFoundedException exception, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;

        ApiResponse<Object> response = ResponseUtil.error(
                exception.getMessage(),
                "User not founded.",
                request.getRequestURI(),
                status.value()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(DriverNotFoundedException.class)
    public ResponseEntity<ApiResponse<Object>> handleDriverNotFoundException(DriverNotFoundedException exception, HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;

        ApiResponse<Object> response = ResponseUtil.error(
                exception.getMessage(),
                "Driver not founded.",
                request.getRequestURI(),
                status.value()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(CnhAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Object>> handleCnhAlreadyExistsException(
            CnhAlreadyExistsException ex,
            HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ApiResponse<Object> response = ResponseUtil.error(
                ex.getMessage(),
                "CNH already in data base",
                request.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    };

    @ExceptionHandler(PlateAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Object>> handlePlateAlreadyExistsException(
            PlateAlreadyExistsException ex,
            HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ApiResponse<Object> response = ResponseUtil.error(
                ex.getMessage(),
                "Plate already in data base",
                request.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    };

    @ExceptionHandler(DriverAlreadyInactiveException.class)
    public ResponseEntity<ApiResponse<Object>> handleDriverAlreadyInactiveException(
            DriverAlreadyInactiveException ex,
            HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ApiResponse<Object> response = ResponseUtil.error(
                ex.getMessage(),
                "Driver already inactive",
                request.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    };

}

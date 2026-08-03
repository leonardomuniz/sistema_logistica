package br.com.muniz.leonardo.gestao_logistica.infraestructure.controllers;

import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.CreateUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.response.ApiResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.CreateUserRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers.UserDTOMapper;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.utils.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("v1/api/users")
@RequiredArgsConstructor
public class UserController {
    private final CreateUserInteractor createUserInteractor;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<Object>> create(@Valid @RequestBody CreateUserRequest userDomainObj, HttpServletRequest servletRequest) {
        User domainObj = UserDTOMapper.toUser(userDomainObj);
        createUserInteractor.execute(domainObj);

        HttpStatus status = HttpStatus.CREATED;
        ApiResponse<Object> response = ResponseUtil.success(
                null,
                "user created with succerss",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }
}

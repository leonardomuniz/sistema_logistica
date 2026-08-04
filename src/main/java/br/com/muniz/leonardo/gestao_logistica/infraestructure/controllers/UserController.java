package br.com.muniz.leonardo.gestao_logistica.infraestructure.controllers;

import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.CreateUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.FindByIdUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.ListUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.UpdateUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.response.ApiResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.CreateUserRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.FindUserResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.ListUserResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.UpdateUserRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers.UserDTOMapper;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.utils.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/api/users")
@RequiredArgsConstructor
public class UserController {
    private final CreateUserInteractor createUserInteractor;
    private final FindByIdUserInteractor findByIdUserInteractor;
    private final ListUserInteractor listUserInteractor;
    private final UpdateUserInteractor updateUserInteractor;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> create(@Valid @RequestBody CreateUserRequest userDomainObj, HttpServletRequest servletRequest) {
        User domainObj = UserDTOMapper.toUser(userDomainObj);
        createUserInteractor.execute(domainObj);

        HttpStatus status = HttpStatus.CREATED;
        ApiResponse<Object> response = ResponseUtil.success(
                null,
                "user created with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FindUserResponse>> getUser(@PathVariable UUID id, HttpServletRequest servletRequest) {
        User domainObj = findByIdUserInteractor.execute(id);
        FindUserResponse dtoResponse = UserDTOMapper.toFindUserResponse(domainObj);

        HttpStatus status = HttpStatus.OK;
        ApiResponse<FindUserResponse> response = ResponseUtil.success(
                dtoResponse,
                "User founded with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ListUserResponse>>> getAllUsers(Pageable pageable, HttpServletRequest servletRequest) {
        List<User> listUser = listUserInteractor.execute(pageable.getPageNumber(), pageable.getPageSize());

        List<ListUserResponse> dtoResponse = UserDTOMapper.toListUserResponse(listUser);

        HttpStatus status = HttpStatus.OK;
        ApiResponse<List<ListUserResponse>> response = ResponseUtil.success(
                dtoResponse,
                "List founded with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> update(
            @Valid @PathVariable UUID id,
            @RequestBody UpdateUserRequest userDomainObj,
            HttpServletRequest servletRequest
    ) {
        User domainObj = UserDTOMapper.toUpdatedUser(userDomainObj, id);
        updateUserInteractor.execute(id, domainObj);

        HttpStatus status = HttpStatus.OK;
        ApiResponse<Object> response = ResponseUtil.success(
                null,
                "user updated with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }
}

package br.com.muniz.leonardo.gestao_logistica.infraestructure.controllers;

import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.CreateUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.CreateUserRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers.UserDTOMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/api/users")
@RequiredArgsConstructor
public class UserController {
    private final CreateUserInteractor createUserInteractor;

    @PostMapping
    public void create(@RequestBody CreateUserRequest userDomainObj) {
        User domainObj = UserDTOMapper.toUser(userDomainObj);
        createUserInteractor.execute(domainObj);
    }
}

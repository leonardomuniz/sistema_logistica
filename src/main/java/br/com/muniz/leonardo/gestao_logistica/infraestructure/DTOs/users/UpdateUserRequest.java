package br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;

public record UpdateUserRequest(
        String email,
        String password,
        String name,
        UserRoles role
) { }

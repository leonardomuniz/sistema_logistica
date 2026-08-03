package br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;

import java.util.UUID;

public record FindUserResponse(
        UUID id,
        String name,
        String email,
        UserRoles role
) { }

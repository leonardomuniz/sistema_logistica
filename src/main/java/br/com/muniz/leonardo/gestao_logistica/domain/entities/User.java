package br.com.muniz.leonardo.gestao_logistica.domain.entities;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;

import java.util.UUID;

public record User(
        UUID id,
        String name,
        String email,
        String password,
        UserRoles role
) { }

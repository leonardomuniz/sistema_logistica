package br.com.muniz.leonardo.gestao_logistica.domain.entities;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;

public record User(String name, String email, String password, UserRoles role) {
}

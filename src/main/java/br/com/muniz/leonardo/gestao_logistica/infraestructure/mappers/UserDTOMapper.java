package br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.CreateUserRequest;

public class UserDTOMapper {
    public static User toUser(CreateUserRequest request) {
        return new User(
                null,
                request.name(),
                request.email(),
                request.password(),
                request.role()
        );
    }
}

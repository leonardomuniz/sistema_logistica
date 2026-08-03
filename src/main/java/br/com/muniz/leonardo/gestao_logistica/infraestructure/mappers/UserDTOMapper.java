package br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.CreateUserRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.FindUserResponse;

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

    public static FindUserResponse toFindUserResponse(User user) {
        return new FindUserResponse(user.id(), user.name(), user.email(), user.role());
    }
}

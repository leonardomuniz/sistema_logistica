package br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.CreateUserRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.FindUserResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.ListUserResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.users.UpdateUserRequest;

import java.util.List;
import java.util.UUID;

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
        return new FindUserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }

    public static List<ListUserResponse> toListUserResponse(List<User> list) {
        return list.stream().map((user -> new ListUserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole()))).toList();
    }

    public static User toUpdatedUser(UpdateUserRequest request, UUID id) {
        return new User(
                id,
                request.name(),
                request.email(),
                request.password(),
                request.role()
        );
    }
}

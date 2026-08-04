package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserNotFoundedException;

import java.util.UUID;

public class UpdateUserInteractor {
    private final UserGateway userGateway;

    public UpdateUserInteractor(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public void execute(UUID id, User input) {
        User user = userGateway.findById(id)
                .orElseThrow(() -> new UserNotFoundedException("User with id " + id + " not founded"));

        if (input.getName() != null) {
            user.setName(input.getName());
        }

        if (input.getEmail() != null) {
            user.setEmail(input.getEmail());
        }

        if (input.getPassword() != null) {
            user.setPassword(input.getPassword());
        }

        if (input.getRole() != null) {
            user.setRole(input.getRole());
        }

        userGateway.save(user);
    }
}

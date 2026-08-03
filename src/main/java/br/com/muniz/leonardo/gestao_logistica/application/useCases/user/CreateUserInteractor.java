package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserAlreadyExistsException;

import java.util.Optional;

public class CreateUserInteractor {
    private final UserGateway userGateway;

    public CreateUserInteractor(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public void execute(User user) {
        Optional<User> response = userGateway.findByEmail(user.email());

        if (response.isPresent()) {
            throw new UserAlreadyExistsException("User with email " + user.email() + " already exists");
        };

        this.userGateway.create(user);
    }
}

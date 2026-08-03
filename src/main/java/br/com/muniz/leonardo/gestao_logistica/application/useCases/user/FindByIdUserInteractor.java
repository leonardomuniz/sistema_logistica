package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserNotFoundedException;

import java.util.UUID;

public class FindByIdUserInteractor {
    private final UserGateway userGateway;

    public FindByIdUserInteractor(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public User execute(UUID id) {
        return userGateway.findById(id).orElseThrow(() -> new UserNotFoundedException("User not founded"));
    }
}

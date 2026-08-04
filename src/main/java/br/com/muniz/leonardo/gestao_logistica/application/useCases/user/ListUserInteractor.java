package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;

import java.util.List;

public class ListUserInteractor {
    private final UserGateway userGateway;

    public ListUserInteractor(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public List<User> execute(int page, int size) {
        return userGateway.findAll(page, size);
    }
}

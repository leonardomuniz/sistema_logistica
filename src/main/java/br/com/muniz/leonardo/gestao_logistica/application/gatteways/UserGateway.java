package br.com.muniz.leonardo.gestao_logistica.application.gatteways;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;

import java.util.Optional;

public interface UserGateway {
    Optional<User> findByEmail(String email);
    void create(User user);
}

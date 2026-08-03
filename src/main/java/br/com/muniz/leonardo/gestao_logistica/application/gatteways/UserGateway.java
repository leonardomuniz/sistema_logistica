package br.com.muniz.leonardo.gestao_logistica.application.gatteways;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;

import java.util.Optional;
import java.util.UUID;

public interface UserGateway {
    Optional<User> findByEmail(String email);
    Optional<User> findById(UUID id);
    void create(User user);
}

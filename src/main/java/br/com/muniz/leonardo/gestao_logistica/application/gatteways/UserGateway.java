package br.com.muniz.leonardo.gestao_logistica.application.gatteways;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserGateway {
    Optional<User> findByEmail(String email);
    Optional<User> findById(UUID id);
    List<User> findAll(int  page, int size);
    void create(User user);
    void save(User user);
}

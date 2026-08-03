package br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.repositories;

import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.UserEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends CrudRepository<UserEntity, UUID> {
    Optional<UserEntity> findByEmail(String email);
}

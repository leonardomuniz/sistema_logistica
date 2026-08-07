package br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.repositories;

import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.DriverEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DriverRepository extends CrudRepository<DriverEntity, UUID> {
    List<DriverEntity> findAll(Pageable pageable);
    Optional<DriverEntity> findByCnh(Integer cnh);
    Optional<DriverEntity> findByPlate(String plate);
}

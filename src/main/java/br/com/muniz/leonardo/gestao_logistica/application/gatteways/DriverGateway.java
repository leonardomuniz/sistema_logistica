package br.com.muniz.leonardo.gestao_logistica.application.gatteways;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DriverGateway {
    Optional<Driver> findById(UUID id);
    List<Driver> findAll(int  page, int size);
    void create(Driver driver);
    void save(Driver driver);
    Optional<Driver> findByCnh(Integer cnh);
    Optional<Driver> findByPlate(String plate);
}

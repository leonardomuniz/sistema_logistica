package br.com.muniz.leonardo.gestao_logistica.infraestructure.gateways;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers.DriverEntityMapper;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.DriverEntity;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.repositories.DriverRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
public class DriverRepositoryGateway implements DriverGateway {
    private final DriverRepository driverRepository;

    @Override
    public Optional<Driver> findById(UUID id) {
        Optional<DriverEntity> driver = driverRepository.findById(id);

        if (driver.isPresent()) {
            Driver domainObj = DriverEntityMapper.toDomainObj(driver.get());

            return Optional.of(domainObj);
        }

        return Optional.empty();
    }

    @Override
    public List<Driver> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<DriverEntity> listDriverEntity = driverRepository.findAll(pageable);
        return listDriverEntity.stream().map(DriverEntityMapper::toDomainObj).toList();
    }

    @Override
    public void create(Driver driverDomainObj) {
        DriverEntity driverEntity = DriverEntityMapper.toEntity(driverDomainObj);
        driverRepository.save(driverEntity);
    }

    @Override
    public void save(Driver driverDomainObj) {
        DriverEntity driverEntity = DriverEntityMapper.toEntity(driverDomainObj);
        driverRepository.save(driverEntity);
    }

    @Override
    public Optional<Driver> findByCnh(Integer cnh) {
        Optional<DriverEntity> driver = driverRepository.findByCnh(cnh);

        if (driver.isPresent()) {
            Driver domainObj = DriverEntityMapper.toDomainObj(driver.get());

            return Optional.of(domainObj);
        }

        return Optional.empty();
    }

    @Override
    public Optional<Driver> findByPlate(String plate) {
        Optional<DriverEntity> driver = driverRepository.findByPlate(plate);

        if (driver.isPresent()) {
            Driver domainObj = DriverEntityMapper.toDomainObj(driver.get());

            return Optional.of(domainObj);
        }

        return Optional.empty();
    }
}

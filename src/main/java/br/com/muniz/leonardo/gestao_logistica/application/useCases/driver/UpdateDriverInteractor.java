package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;


import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.CnhAlreadyExistsException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverNotFoundedException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.PlateAlreadyExistsException;

import java.util.Optional;
import java.util.UUID;

public class UpdateDriverInteractor {
    private final DriverGateway driverGateway;

    public UpdateDriverInteractor(DriverGateway driverGateway) {
        this.driverGateway = driverGateway;
    }

    public void execute(UUID id, Driver input) {
        Driver driver = driverGateway
                .findById(id)
                .orElseThrow(() -> new DriverNotFoundedException("Driver with id " + id + " not founded"));

        Optional<Driver> cnh = driverGateway
                .findByCnh(input.getCnh());

        if (cnh.isPresent()) {
            throw new CnhAlreadyExistsException("CNH " + input.getCnh() + " already exists");
        }

        Optional<Driver> plate = driverGateway
                .findByPlate(input.getPlate());

        if (plate.isPresent()) {
            throw new PlateAlreadyExistsException("Plate " + input.getPlate() + " already exists");
        }

        if (input.getName() != null) {
            driver.setName(input.getName());
        }

        if (input.getCnh() != null) {
            driver.setCnh(input.getCnh());
        }

        if (input.getPlate() != null) {
            driver.setPlate(input.getPlate());
        }

        driverGateway.save(driver);
    }
}

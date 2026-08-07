package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverAlreadyInactiveException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverNotFoundedException;

import java.util.UUID;

public class DeleteDriverInteractor {
    private final DriverGateway driverGateway;

    public DeleteDriverInteractor(DriverGateway driverGateway) {
        this.driverGateway = driverGateway;
    }

    public void execute(UUID id) {
        Driver driver = driverGateway
                .findById(id)
                .orElseThrow(() -> new DriverNotFoundedException("Driver with id " + id + " not founded"));

        if (driver.getStatus() == DriverStatus.INACTIVE) {
            throw new DriverAlreadyInactiveException("Driver with id " + id + " is already inactive");
        };

        driver.setStatus(DriverStatus.INACTIVE);

        driverGateway.save(driver);
    }
}

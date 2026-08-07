package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverNotFoundedException;

import java.util.UUID;

public class FindByIdDriverInteractor {
    private final DriverGateway driverGateway;

    public FindByIdDriverInteractor(DriverGateway driverGateway) {
        this.driverGateway = driverGateway;
    }

    public Driver execute(UUID id) {
        return driverGateway
                .findById(id)
                .orElseThrow(() -> new DriverNotFoundedException("Driver with id " + id + " not founded"));
    }
}

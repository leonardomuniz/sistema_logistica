package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;

import java.util.List;

public class ListDriverInteractor {
    private final DriverGateway driverGateway;

    public ListDriverInteractor(DriverGateway driverGateway) {
        this.driverGateway = driverGateway;
    }

    public List<Driver> execute(int page, int size) {
        return driverGateway.findAll(page, size);
    }
}

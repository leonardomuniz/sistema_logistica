package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.CnhAlreadyExistsException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.PlateAlreadyExistsException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserNotFoundedException;

import java.util.Optional;
import java.util.UUID;

public class CreateDriverInteractor {
    private final DriverGateway driverGateway;
    private final UserGateway userGateway;

    public CreateDriverInteractor(DriverGateway driverGateway, UserGateway userGateway) {
        this.driverGateway = driverGateway;
        this.userGateway = userGateway;
    }

    public void execute(Driver input, UUID userId) {
        User user = userGateway.findById(userId)
                .orElseThrow(() -> new UserNotFoundedException("User not found"));

        input.setUser(user);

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

        input.setStatus(DriverStatus.AVAILABLE);

        driverGateway.create(input);
    }
}

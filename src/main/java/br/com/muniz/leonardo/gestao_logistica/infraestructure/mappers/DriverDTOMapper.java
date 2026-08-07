package br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.CreateDriverRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.FindDriverResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.ListDriverResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.UpdateDriverRequest;

import java.util.List;
import java.util.UUID;

public class DriverDTOMapper {
    public static Driver toDriver(CreateDriverRequest request) {
        return new Driver(
                null,
                request.name(),
                request.cnh(),
                request.plate(),
                DriverStatus.AVAILABLE,
                null
        );
    }

    public static FindDriverResponse toFindDriverResponse(Driver driver) {
        return new FindDriverResponse(
                driver.getId(),
                driver.getName(),
                driver.getCnh(),
                driver.getPlate(),
                driver.getStatus(),
                driver.getUser().getId()
        );
    }

    public static List<ListDriverResponse> toListDriverResponse(List<Driver> list) {
        return list.stream().map((driver -> new ListDriverResponse(
                driver.getId(),
                driver.getName(),
                driver.getCnh(),
                driver.getPlate(),
                driver.getStatus(),
                driver.getUser().getId()
        ))).toList();
    }

    public static Driver toUpdatedDriver(UpdateDriverRequest request, UUID id) {
        return new Driver(
                id,
                request.name(),
                request.cnh(),
                request.plate(),
                null,
                null
        );
    }

}

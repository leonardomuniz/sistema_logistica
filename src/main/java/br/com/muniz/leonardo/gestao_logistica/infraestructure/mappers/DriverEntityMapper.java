package br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.DriverEntity;

public class DriverEntityMapper {

    public static DriverEntity toEntity(Driver driverDomainObj) {
        return DriverEntity.builder()
                .id(driverDomainObj.getId())
                .name(driverDomainObj.getName())
                .cnh(driverDomainObj.getCnh())
                .plate(driverDomainObj.getPlate())
                .status(driverDomainObj.getStatus())
                .build();
    }

    public static Driver toDomainObj(DriverEntity driverEntity) {
        return new Driver(
                driverEntity.getId(),
                driverEntity.getName(),
                driverEntity.getCnh(),
                driverEntity.getPlate(),
                driverEntity.getStatus()
        );
    }
}

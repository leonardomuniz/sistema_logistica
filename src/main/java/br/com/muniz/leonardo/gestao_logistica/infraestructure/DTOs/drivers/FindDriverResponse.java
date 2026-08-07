package br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;

import java.util.UUID;

public record FindDriverResponse(
        UUID id,
        String name,
        Integer cnh,
        String plate,
        DriverStatus status,
        UUID userId
) {
}

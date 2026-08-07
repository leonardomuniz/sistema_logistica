package br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers;

import java.util.UUID;

public record CreateDriverRequest(
        String name,
        Integer cnh,
        String plate,
        UUID userId
) { }

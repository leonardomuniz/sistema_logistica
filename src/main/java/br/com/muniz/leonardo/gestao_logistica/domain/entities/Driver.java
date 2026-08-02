package br.com.muniz.leonardo.gestao_logistica.domain.entities;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;

public record Driver(String name, Integer cnh, String plate, DriverStatus status) {
}

package br.com.muniz.leonardo.gestao_logistica.config;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.gateways.DriverRepositoryGateway;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.repositories.DriverRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DriverConfig {

    @Bean
    DriverGateway driverGateway(DriverRepository driverRepository) {
        return new DriverRepositoryGateway(driverRepository);
    }
}

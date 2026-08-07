package br.com.muniz.leonardo.gestao_logistica.config;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.driver.*;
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

    @Bean
    CreateDriverInteractor createDriverInteractor(DriverGateway driverGateway,  UserGateway userGateway) {
        return new CreateDriverInteractor(driverGateway, userGateway);
    }

    @Bean
    UpdateDriverInteractor updateDriverInteractor(DriverGateway driverGateway) {
        return new UpdateDriverInteractor(driverGateway);
    }

    @Bean
    ListDriverInteractor listDriverInteractor(DriverGateway driverGateway) {
        return new ListDriverInteractor(driverGateway);
    }

    @Bean
    FindByIdDriverInteractor findByIdDriverInteractor(DriverGateway driverGateway) {
        return new FindByIdDriverInteractor(driverGateway);
    }

    @Bean
    DeleteDriverInteractor deleteDriverInteractor(DriverGateway driverGateway) {
        return new DeleteDriverInteractor(driverGateway);
    }
}

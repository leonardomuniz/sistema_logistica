package br.com.muniz.leonardo.gestao_logistica.config;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.CreateUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.FindByIdUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.ListUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.application.useCases.user.UpdateUserInteractor;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.gateways.UserRepositoryGateway;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.repositories.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

    @Bean
    CreateUserInteractor createUserInteractor(UserGateway userGateway) {
        return new CreateUserInteractor(userGateway);
    }

    @Bean
    FindByIdUserInteractor findByIdUserInteractor(UserGateway userGateway) { return new FindByIdUserInteractor(userGateway); }

    @Bean
    ListUserInteractor listUserInteractor(UserGateway userGateway) { return new ListUserInteractor(userGateway); }

    @Bean
    UpdateUserInteractor updateUserInteractor(UserGateway userGateway) { return new UpdateUserInteractor(userGateway); }

    @Bean
    UserGateway userGateway(UserRepository userRepository) {
        return new UserRepositoryGateway(userRepository);
    }

}

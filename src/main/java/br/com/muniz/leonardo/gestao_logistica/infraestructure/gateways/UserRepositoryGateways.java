package br.com.muniz.leonardo.gestao_logistica.infraestructure.gateways;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers.UserEntityMapper;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.UserEntity;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.repositories.UserRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class UserRepositoryGateways implements UserGateway {
    private final UserRepository userRepository;

    @Override
    public void create(User userDomainObj) {
        UserEntity userEntity = UserEntityMapper.toEntity(userDomainObj);
        userRepository.save(userEntity);
    }
}

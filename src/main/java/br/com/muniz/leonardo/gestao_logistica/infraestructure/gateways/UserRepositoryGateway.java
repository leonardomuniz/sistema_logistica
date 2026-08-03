package br.com.muniz.leonardo.gestao_logistica.infraestructure.gateways;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers.UserEntityMapper;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.UserEntity;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.repositories.UserRepository;
import lombok.AllArgsConstructor;

import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
public class UserRepositoryGateway implements UserGateway {
    private final UserRepository userRepository;

    @Override
    public Optional<User> findByEmail(String email) {
        Optional<UserEntity> user = userRepository.findByEmail(email);

        if (user.isPresent()) {
            User domainObj = UserEntityMapper.toDomainObj(user.get());

            return Optional.of(domainObj);
        }

        return Optional.empty();
    }

    @Override
    public Optional<User> findById(UUID id) {
        Optional<UserEntity> user = userRepository.findById(id);

        if (user.isPresent()) {
            User domainObj = UserEntityMapper.toDomainObj(user.get());

            return Optional.of(domainObj);
        }

        return Optional.empty();
    }

    @Override
    public void create(User userDomainObj) {
        UserEntity userEntity = UserEntityMapper.toEntity(userDomainObj);
        userRepository.save(userEntity);
    }
}

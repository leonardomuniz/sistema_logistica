package br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.UserEntity;

public class UserEntityMapper {
    public static UserEntity toEntity(User userDomainObj) {
        return UserEntity.builder()
                .id(userDomainObj.getId())
                .email(userDomainObj.getEmail())
                .name(userDomainObj.getName())
                .password(userDomainObj.getPassword())
                .role(userDomainObj.getRole())
                .build();
    };

    public static User toDomainObj(UserEntity userEntity) {
        return new User(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                userEntity.getPassword(),
                userEntity.getRole()
        );
    };
}

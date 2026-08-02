package br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers;

import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities.UserEntity;

public class UserEntityMapper {
    public static UserEntity toEntity(User userDomainObj) {
        return UserEntity.builder()
                .id(userDomainObj.id())
                .email(userDomainObj.email())
                .name(userDomainObj.name())
                .password(userDomainObj.password())
                .role(userDomainObj.role())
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

package br.com.muniz.leonardo.gestao_logistica.infraestructure.persistences.entities;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "USERS")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, length = 6)
    private String password;

    @Enumerated(EnumType.STRING)
    private UserRoles role = UserRoles.ROLE_DRIVER;

}

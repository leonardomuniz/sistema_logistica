package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserNotFoundedException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindByIdUserInteractorTest {

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private FindByIdUserInteractor findByIdUserInteractor;

    @Test
    @DisplayName("Should find user if exists")
    void shouldFindUserIfExists() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        User user = new User(
                uuid,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        when(userGateway.findById(user.getId())).thenReturn(Optional.of(user));

        // Act
        User response = findByIdUserInteractor.execute(uuid);

        // Assert
        assertEquals(user, response);
        verify(userGateway, times(1)).findById(user.getId());
    }

    @Test
    @DisplayName("Should throw exception if not found user")
    void shouldThrowExceptionIfNotFoundUser() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        User user = new User(
                uuid,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        when(userGateway.findById(user.getId())).thenReturn(Optional.empty());

        // Act & Assert
        UserNotFoundedException exception = assertThrows(UserNotFoundedException.class, () -> findByIdUserInteractor.execute(uuid));

        assertEquals("User not founded", exception.getMessage());

        verify(userGateway, times(1)).findById(user.getId());
    }
}
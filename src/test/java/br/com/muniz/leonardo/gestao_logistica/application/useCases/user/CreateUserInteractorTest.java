package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserAlreadyExistsException;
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
class CreateUserInteractorTest {

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private CreateUserInteractor createUserInteractor;

    @Test
    @DisplayName("Should create an user with success")
    void shouldCreateUserWithSuccess() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        User user = new User(
                uuid,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        when(userGateway.findByEmail(user.getEmail())).thenReturn(Optional.empty());
        // Act
        createUserInteractor.execute(user);

        // Assert
        verify(userGateway, times(1)).findByEmail(user.getEmail());
        verify(userGateway, times(1)).create(user);
    }

    @Test
    @DisplayName("Should throw exception when user email already exists")
    void shouldThrowExceptionWhenUserEmailAlreadyExists() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        User user = new User(
                uuid,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        when(userGateway.findByEmail(user.getEmail())).thenReturn(Optional.of(user));

        //Act & Assert
        UserAlreadyExistsException exception = assertThrows(UserAlreadyExistsException.class, () -> createUserInteractor.execute(user));

        assertEquals("User with email " + user.getEmail() + " already exists", exception.getMessage());

        verify(userGateway, times(1)).findByEmail(user.getEmail());
        verify(userGateway, never()).create(any(User.class));

    }

}
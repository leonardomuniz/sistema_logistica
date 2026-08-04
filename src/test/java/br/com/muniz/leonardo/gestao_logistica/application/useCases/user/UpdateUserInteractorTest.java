package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.UserNotFoundedException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class UpdateUserInteractorTest {

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private UpdateUserInteractor updateUserInteractor;

    @Captor
    private ArgumentCaptor<User> userArgumentCaptor;

    @Test
    @DisplayName("Should throw exception if not found user")
    void shouldThrowExceptionIfNotFoundUser() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        User user = new User();

        when(userGateway.findById(uuid)).thenReturn(Optional.empty());

        // Act & Assert
        UserNotFoundedException exception = assertThrows(UserNotFoundedException.class, () -> updateUserInteractor.execute(uuid, user));

        assertEquals("User with id " + uuid + " not founded", exception.getMessage());

        verify(userGateway, times(1)).findById(uuid);
    }

    @Test
    @DisplayName("Should update user with all camps passed")
    void shouldUpdateUserWithAllCamps() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        User originalUser = new User(
                uuid,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        User updatedUser = new User(
                uuid,
                "Rodlofo, o tolo",
                "rodolfo.rolo@gmail.com",
                "tentativa1234",
                UserRoles.ROLE_ADMIN
        );

        when(userGateway.findById(uuid)).thenReturn(Optional.of(originalUser));

        // Act
        updateUserInteractor.execute(uuid, updatedUser);

        // Assert
        verify(userGateway, times(1)).findById(uuid);
        verify(userGateway, times(1)).save(userArgumentCaptor.capture());

        User user = userArgumentCaptor.getValue();

        assertEquals("Rodlofo, o tolo", user.getName());
        assertEquals("rodolfo.rolo@gmail.com", user.getEmail());
        assertEquals("tentativa1234", user.getPassword());
        assertEquals(UserRoles.ROLE_ADMIN, user.getRole());
    }


    @Test
    @DisplayName("Should update user with only email passed")
    void shouldUpdateUserWithOnlyEmail() {
        // Arrange
        UUID uuid = UUID.randomUUID();
        User originalUser = new User(
                uuid,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        User updatedUser = new User(
                null,
                null,
                "rodolfo.rolo@gmail.com",
                null,
                null
        );

        when(userGateway.findById(uuid)).thenReturn(Optional.of(originalUser));

        // Act
        updateUserInteractor.execute(uuid, updatedUser);

        // Assert
        verify(userGateway, times(1)).findById(uuid);
        verify(userGateway, times(1)).save(userArgumentCaptor.capture());

        User user = userArgumentCaptor.getValue();

        assertEquals("Bob, o bobo", user.getName());
        assertEquals("rodolfo.rolo@gmail.com", user.getEmail());
        assertEquals("teste123", user.getPassword());
        assertEquals(UserRoles.ROLE_DRIVER, user.getRole());
    }

}
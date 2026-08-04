package br.com.muniz.leonardo.gestao_logistica.application.useCases.user;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListUserInteractorTest {

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private ListUserInteractor listUserInteractor;

    @Test
    @DisplayName("Should return a list of users with success")
    void shouldReturnListOfUsersWithSuccess() {
        // Arrange
        int page = 1;
        int size = 10;

        User user1 = new User(
                UUID.randomUUID(),
                "Alice",
                "alice@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        User user2 = new User(
                UUID.randomUUID(),
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        List<User> users = List.of(user1, user2);

        when(userGateway.findAll(page, size)).thenReturn(users);

        // Act
        List<User> response = listUserInteractor.execute(page, size);

        // Assert
        assertNotNull(response);
        assertEquals(users, response);
        assertEquals(2, response.size());
        verify(userGateway, times(1)).findAll(page, size);
    }

    @Test
    @DisplayName("Should return an empty list when no users are found")
    void shouldReturnAnEmptyListWhenNoUsersAreFound() {
        // Arrange
        int page = 1;
        int size = 10;

        when(userGateway.findAll(page, size)).thenReturn(List.of());

        // Act
        List<User> response = listUserInteractor.execute(page, size);

        assertNotNull(response);
        assertTrue(response.isEmpty());
        verify(userGateway, times(1)).findAll(page, size);
    }
}
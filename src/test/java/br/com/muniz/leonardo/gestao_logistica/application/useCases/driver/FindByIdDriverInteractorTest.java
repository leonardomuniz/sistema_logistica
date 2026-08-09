package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverNotFoundedException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindByIdDriverInteractorTest {

    @Mock
    private DriverGateway driverGateway;

    @InjectMocks
    private FindByIdDriverInteractor findByIdDriverInteractor;

    @Test
    @DisplayName("Should find user with success")
    void shouldFindUserWithSuccess() {
        // Arrange
        UUID driverId = UUID.randomUUID();
        Driver driver = new Driver(
                driverId,
                "Bob, o bobo",
                123456789,
                "ABC-1234",
                DriverStatus.AVAILABLE,
                new User()
        );

        when(driverGateway.findById(driverId)).thenReturn(Optional.of(driver));

        // Act
        Driver response = findByIdDriverInteractor.execute(driverId);

        // Assert
        assertEquals(driver, response);
    }

    @Test
    @DisplayName("Should throw error when not find user")
    void shouldThrowErrorWhenNotFindUser() {
        // Arrange
        UUID uuid = UUID.randomUUID();

        when(driverGateway.findById(uuid)).thenReturn(Optional.empty());
        // Act & Assert
        DriverNotFoundedException exception = assertThrows(DriverNotFoundedException.class, () -> findByIdDriverInteractor.execute(uuid));

        assertEquals("Driver with id " + uuid + " not founded", exception.getMessage());

        verify(driverGateway, times(1)).findById(uuid);
    }
}
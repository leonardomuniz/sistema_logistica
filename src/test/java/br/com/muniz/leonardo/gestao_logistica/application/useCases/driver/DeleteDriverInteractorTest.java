package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverAlreadyInactiveException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverNotFoundedException;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteDriverInteractorTest {

    @Mock
    private DriverGateway driverGateway;

    @InjectMocks
    private DeleteDriverInteractor deleteDriverInteractor;

    @Captor
    private ArgumentCaptor<Driver> driverArgumentCaptor;

    @Test
    @DisplayName("Should delete user with success")
    void shouldDeleteUserWithSuccess() {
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
        deleteDriverInteractor.execute(driverId);

        // Assert
        verify(driverGateway, times(1)).findById(driverId);
        verify(driverGateway, times(1)).save(driverArgumentCaptor.capture());

        Driver actualDriver = driverArgumentCaptor.getValue();

        assertEquals(driverId, actualDriver.getId());
        assertEquals("Bob, o bobo", actualDriver.getName());
        assertEquals(123456789, actualDriver.getCnh());
    }

    @Test
    @DisplayName("Should throw exception when driver not found")
    void shouldThrowExceptionWhenDriverNotFound() {
        // Arrange
        UUID uuid = UUID.randomUUID();

        when(driverGateway.findById(uuid)).thenReturn(Optional.empty());
        // Act & Assert
        DriverNotFoundedException  exception = assertThrows(DriverNotFoundedException.class, () -> deleteDriverInteractor.execute(uuid));

        assertEquals("Driver with id " + uuid + " not founded", exception.getMessage());

        verify(driverGateway, times(1)).findById(uuid);
    }

    @Test
    @DisplayName("Should throw exception when user is already inactive")
    void shouldDeleteUserWithAlreadyInactive() {
        // Arrange
        UUID driverId = UUID.randomUUID();
        Driver driver = new Driver(
                driverId,
                "Bob, o bobo",
                123456789,
                "ABC-1234",
                DriverStatus.INACTIVE,
                new User()
        );

        when(driverGateway.findById(driverId)).thenReturn(Optional.of(driver));
        // Act & Assert
        DriverAlreadyInactiveException exception = assertThrows(DriverAlreadyInactiveException.class, () -> deleteDriverInteractor.execute(driverId));

        assertEquals("Driver with id " + driverId + " is already inactive", exception.getMessage());

        verify(driverGateway, times(1)).findById(driverId);
    }
}
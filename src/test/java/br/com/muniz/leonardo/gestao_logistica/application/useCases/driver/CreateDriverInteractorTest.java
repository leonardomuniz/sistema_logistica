package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.application.gatteways.UserGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.UserRoles;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.CnhAlreadyExistsException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.PlateAlreadyExistsException;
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
class CreateDriverInteractorTest {

    @Mock
    private DriverGateway driverGateway;

    @Mock
    private UserGateway userGateway;

    @InjectMocks
    private CreateDriverInteractor createDriverInteractor;

    @Test
    @DisplayName("Should create a driver with success")
    void shouldCreateDriverWithSuccess() {
        // Arrange
        UUID userId = UUID.randomUUID();
        User user = new User();
        user.setId(userId);

        Driver driver = new Driver();
        driver.setCnh(123456789);
        driver.setPlate("ABC-1234");

        when(userGateway.findById(userId)).thenReturn(Optional.of(user));
        when(driverGateway.findByCnh(driver.getCnh())).thenReturn(Optional.empty());
        when(driverGateway.findByPlate(driver.getPlate())).thenReturn(Optional.empty());

        // Act
        createDriverInteractor.execute(driver, userId);

        // Assert
        assertEquals(user, driver.getUser());
        assertEquals(DriverStatus.AVAILABLE, driver.getStatus());

        verify(userGateway, times(1)).findById(userId);
        verify(driverGateway, times(1)).findByCnh(driver.getCnh());
        verify(driverGateway, times(1)).findByPlate(driver.getPlate());
        verify(driverGateway, times(1)).create(driver);
    }

    @Test
    @DisplayName("Should throw exception when user not found")
    void shouldThrowExceptionWhenUserNotFound() {
        // Arrange
        UUID userId = UUID.randomUUID();

        Driver driver = new Driver();
        driver.setCnh(123456789);
        driver.setPlate("ABC-1234");

        when(userGateway.findById(userId)).thenReturn(Optional.empty());
        // Act & Assert
        UserNotFoundedException exception = assertThrows(UserNotFoundedException.class, () -> createDriverInteractor.execute(driver, userId));

        assertEquals("User not found", exception.getMessage());
        verify(userGateway, times(1)).findById(userId);
    }

    @Test
    @DisplayName("Should throw exception when CNH already exists")
    void shouldThrowExceptionWhenCnhAlreadyExists() {
        // Arrange
        UUID userId = UUID.randomUUID();
        UUID driverId = UUID.randomUUID();

        User user = new User(
                userId,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        Driver driver = new Driver();
        driver.setCnh(123456789);
        driver.setPlate("ABC-1234");

        Driver driverCnhFounded = new Driver();
        driverCnhFounded.setCnh(123456789);

        when(userGateway.findById(userId)).thenReturn(Optional.of(user));
        when(driverGateway.findByCnh(driver.getCnh())).thenReturn(Optional.of(driverCnhFounded));

        // Act & Assert

        CnhAlreadyExistsException exception = assertThrows(CnhAlreadyExistsException.class, () -> createDriverInteractor.execute(driver, userId));
        assertEquals("CNH " + driverCnhFounded.getCnh() + " already exists", exception.getMessage());

        verify(userGateway, times(1)).findById(userId);
        verify(driverGateway, times(1)).findByCnh(driver.getCnh());
    }

    @Test
    @DisplayName("Should throw exception when plate already exists")
    void shouldThrowExceptionWhenPlateAlreadyExists() {
        // Arrange
        UUID userId = UUID.randomUUID();
        UUID driverId = UUID.randomUUID();

        User user = new User(
                userId,
                "Bob, o bobo",
                "bob.bobo@gmail.com",
                "teste123",
                UserRoles.ROLE_DRIVER
        );

        Driver driver = new Driver();
        driver.setCnh(123456789);
        driver.setPlate("ABC-1234");

        Driver driverCnhFounded = new Driver();
        driverCnhFounded.setCnh(123456789);
        driverCnhFounded.setPlate("ABC-1234");

        when(userGateway.findById(userId)).thenReturn(Optional.of(user));
        when(driverGateway.findByCnh(driver.getCnh())).thenReturn(Optional.empty());
        when(driverGateway.findByPlate(driver.getPlate())).thenReturn(Optional.of(driverCnhFounded));

        // Act & Assert

        PlateAlreadyExistsException exception = assertThrows(PlateAlreadyExistsException.class, () -> createDriverInteractor.execute(driver, userId));
        assertEquals("Plate " + driverCnhFounded.getPlate() + " already exists", exception.getMessage());

        verify(userGateway, times(1)).findById(userId);
        verify(driverGateway, times(1)).findByCnh(driver.getCnh());
    }

}
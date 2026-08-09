package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.CnhAlreadyExistsException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.DriverNotFoundedException;
import br.com.muniz.leonardo.gestao_logistica.domain.exceptions.PlateAlreadyExistsException;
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
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class UpdateDriverInteractorTest {

    @Mock
    private DriverGateway driverGateway;

    @InjectMocks
    private UpdateDriverInteractor updateDriverInteractor;

    @Captor
    private ArgumentCaptor<Driver> driverArgumentCaptor;

    @Test
    @DisplayName("Should throw exception when CNH already exists")
    void shouldThrowExceptionWhenCnhAlreadyExists() {
        // Arrange
        UUID id = UUID.randomUUID();
        Driver driver = new Driver();
        driver.setId(id);
        driver.setCnh(123456789);
        driver.setPlate("ABC-1234");

        Driver driverCnhFounded = new Driver();
        driverCnhFounded.setCnh(123456789);

        when(driverGateway.findById(id)).thenReturn(Optional.of(driver));
        when(driverGateway.findByCnh(driver.getCnh())).thenReturn(Optional.of(driverCnhFounded));

        // Act & Assert

        CnhAlreadyExistsException exception = assertThrows(CnhAlreadyExistsException.class, () -> updateDriverInteractor.execute(id, driver));
        assertEquals("CNH " + driverCnhFounded.getCnh() + " already exists", exception.getMessage());

        verify(driverGateway, times(1)).findByCnh(driver.getCnh());
    }

    @Test
    @DisplayName("Should throw exception when plate already exists")
    void shouldThrowExceptionWhenPlateAlreadyExists() {
        // Arrange
        UUID id = UUID.randomUUID();
        Driver driver = new Driver();
        driver.setId(id);
        driver.setCnh(123456789);
        driver.setPlate("ABC-1234");

        Driver driverPlateFounded = new Driver();
        driverPlateFounded.setCnh(123456789);
        driverPlateFounded.setPlate("ABC-1234");

        when(driverGateway.findById(id)).thenReturn(Optional.of(driver));
        when(driverGateway.findByCnh(driver.getCnh())).thenReturn(Optional.empty());
        when(driverGateway.findByPlate(driver.getPlate())).thenReturn(Optional.of(driverPlateFounded));

        // Act & Assert

        PlateAlreadyExistsException exception = assertThrows(PlateAlreadyExistsException.class, () -> updateDriverInteractor.execute(id, driver));
        assertEquals("Plate " + driverPlateFounded.getPlate() + " already exists", exception.getMessage());

        verify(driverGateway, times(1)).findByCnh(driver.getCnh());
    }

    @Test
    @DisplayName("Should throw error when not find driver")
    void shouldThrowErrorWhenNotFindDriver() {
        // Arrange
        UUID uuid = UUID.randomUUID();

        when(driverGateway.findById(uuid)).thenReturn(Optional.empty());
        // Act & Assert
        DriverNotFoundedException exception = assertThrows(DriverNotFoundedException.class, () -> updateDriverInteractor.execute(uuid, new  Driver()));

        assertEquals("Driver with id " + uuid + " not founded", exception.getMessage());

        verify(driverGateway, times(1)).findById(uuid);
    }

    @Test
    @DisplayName("Should update Driver with all camps passed")
    void shouldUpdateDriverithAllCamps() {
        UUID driverId = UUID.randomUUID();
        Driver originalDriver = new Driver(
                driverId,
                "Bob, o bobo",
                123456789,
                "ABC-1234",
                DriverStatus.AVAILABLE,
                new User()
        );

        Driver updatedDriver = new Driver(
                driverId,
                "Rodlofo, o tolo",
                12345679,
                "ABC-12345",
                DriverStatus.IN_TRANSIT,
                new User()
        );

        when(driverGateway.findById(driverId)).thenReturn(Optional.of(originalDriver));
        when(driverGateway.findByCnh(updatedDriver.getCnh())).thenReturn(Optional.empty());
        when(driverGateway.findByPlate(updatedDriver.getPlate())).thenReturn(Optional.empty());

        // Act
        updateDriverInteractor.execute(driverId, updatedDriver);

        // Assert
        verify(driverGateway, times(1)).findByCnh(originalDriver.getCnh());
        verify(driverGateway, times(1)).findByPlate(originalDriver.getPlate());
        verify(driverGateway, times(1)).findById(originalDriver.getId());
        verify(driverGateway, times(1)).save(driverArgumentCaptor.capture());

        Driver driver = driverArgumentCaptor.getValue();

        assertEquals(updatedDriver.getCnh(), driver.getCnh());
        assertEquals(updatedDriver.getPlate(), driver.getPlate());
    }

    @Test
    @DisplayName("Should update Driver with only cnh passed")
    void shouldUpdateDriverWithOnlyCnhPassed() {
        UUID driverId = UUID.randomUUID();
        Driver originalDriver = new Driver(
                driverId,
                "Bob, o bobo",
                123456789,
                "ABC-1234",
                DriverStatus.AVAILABLE,
                new User()
        );

        Driver updatedDriver = new Driver(
                null,
                null,
                12345679,
                null,
                null,
                null
        );

        when(driverGateway.findById(driverId)).thenReturn(Optional.of(originalDriver));
        when(driverGateway.findByCnh(updatedDriver.getCnh())).thenReturn(Optional.empty());
        when(driverGateway.findByPlate(updatedDriver.getPlate())).thenReturn(Optional.empty());

        // Act
        updateDriverInteractor.execute(driverId, updatedDriver);

        // Assert
        verify(driverGateway, times(1)).findByCnh(updatedDriver.getCnh());
        verify(driverGateway, times(1)).findByPlate(updatedDriver.getPlate());
        verify(driverGateway, times(1)).findById(driverId);
        verify(driverGateway, times(1)).save(driverArgumentCaptor.capture());

        Driver driver = driverArgumentCaptor.getValue();

        assertEquals(updatedDriver.getCnh(), driver.getCnh());
        assertEquals(originalDriver.getPlate(), driver.getPlate());
    }

}
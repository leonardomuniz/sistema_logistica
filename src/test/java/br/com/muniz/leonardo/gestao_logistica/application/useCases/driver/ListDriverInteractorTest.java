package br.com.muniz.leonardo.gestao_logistica.application.useCases.driver;

import br.com.muniz.leonardo.gestao_logistica.application.gatteways.DriverGateway;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.User;
import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListDriverInteractorTest {

    @Mock
    private DriverGateway driverGateway;

    @InjectMocks
    private ListDriverInteractor listDriverInteractor;

    @Test
    @DisplayName("Should return a list of drivers with success")
    void shouldReturnAListOfDriversWithSuccess() {
        // Arrange
        int page = 1;
        int size = 10;

        Driver driver1 = new Driver(
                UUID.randomUUID(),
                "Bob, o bobo",
                123456789,
                "ABC-1234",
                DriverStatus.AVAILABLE,
                new User()
        );

        Driver driver2 = new Driver(
                UUID.randomUUID(),
                "Rodolfo, o bobo",
                12345678,
                "ABC-1235",
                DriverStatus.AVAILABLE,
                new User()
        );

        List<Driver> drivers = List.of(driver1, driver2);

        when(driverGateway.findAll(page, size)).thenReturn(drivers);
        // Act
        List<Driver> response = listDriverInteractor.execute(page, size);

        // Assert
        assertNotNull(response);
        assertEquals(drivers, response);
        assertEquals(2, response.size());
        verify(driverGateway, times(1)).findAll(page, size);
    }


    @Test
    @DisplayName("Should return an empty list when no drivers are found")
    void shouldReturnAnEmptyListWhenNoDriversAreFound() {
        // Arrange
        int page = 1;
        int size = 10;

        when(driverGateway.findAll(page, size)).thenReturn(Collections.emptyList());

        // Act
        List<Driver> response = listDriverInteractor.execute(page, size);

        assertNotNull(response);
        assertTrue(response.isEmpty());
        verify(driverGateway, times(1)).findAll(page, size);
    }
}
package br.com.muniz.leonardo.gestao_logistica.infraestructure.controllers;

import br.com.muniz.leonardo.gestao_logistica.application.useCases.driver.*;
import br.com.muniz.leonardo.gestao_logistica.domain.entities.Driver;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.CreateDriverRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.FindDriverResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.ListDriverResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.drivers.UpdateDriverRequest;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.DTOs.response.ApiResponse;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.mappers.DriverDTOMapper;
import br.com.muniz.leonardo.gestao_logistica.infraestructure.utils.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/api/drivers")
@RequiredArgsConstructor
public class DriverController {
    private final CreateDriverInteractor createDriverInteractor;
    private final DeleteDriverInteractor deleteDriverInteractor;
    private final UpdateDriverInteractor updateDriverInteractor;
    private final ListDriverInteractor listDriverInteractor;
    private final FindByIdDriverInteractor findByIdDriverInteractor;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> create(
            @Valid @RequestBody CreateDriverRequest input,
            HttpServletRequest servletRequest
    ) {
        Driver domainObj = DriverDTOMapper.toDriver(input);

        createDriverInteractor.execute(domainObj, input.userId());

        HttpStatus status = HttpStatus.CREATED;
        ApiResponse<Object> response = ResponseUtil.success(
                null,
                "Driver created with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ListDriverResponse>>> getAllDrivers(
            Pageable pageable,
            HttpServletRequest servletRequest
    ) {
        List<Driver> listDriver = listDriverInteractor.execute(pageable.getPageNumber(), pageable.getPageSize());

        List<ListDriverResponse> dtoFormated = DriverDTOMapper.toListDriverResponse(listDriver);

        HttpStatus status = HttpStatus.OK;
        ApiResponse<List<ListDriverResponse>> response = ResponseUtil.success(
                dtoFormated,
                "List of drivers founded with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FindDriverResponse>> getUser(@PathVariable UUID id, HttpServletRequest servletRequest) {
        Driver domainObj = findByIdDriverInteractor.execute(id);
        FindDriverResponse dtoResponse = DriverDTOMapper.toFindDriverResponse(domainObj);

        HttpStatus status = HttpStatus.OK;
        ApiResponse<FindDriverResponse> response = ResponseUtil.success(
                dtoResponse,
                "Driver founded with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> update(
            @Valid @PathVariable UUID id,
            @RequestBody UpdateDriverRequest driverDomainObj,
            HttpServletRequest servletRequest
    ) {
        Driver domainObj = DriverDTOMapper.toUpdatedDriver(driverDomainObj, id);
        updateDriverInteractor.execute(id, domainObj);

        HttpStatus status = HttpStatus.OK;
        ApiResponse<Object> response = ResponseUtil.success(
                null,
                "driver updated with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(
            @PathVariable UUID id,
            HttpServletRequest servletRequest
    ) {
        deleteDriverInteractor.execute(id);

        HttpStatus status = HttpStatus.OK;
        ApiResponse<Object> response = ResponseUtil.success(
                null,
                "Driver deleted with success",
                servletRequest.getRequestURI(),
                status.value()
        );

        return new ResponseEntity<>(response, status);
    }
}

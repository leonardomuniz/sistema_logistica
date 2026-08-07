package br.com.muniz.leonardo.gestao_logistica.domain.entities;

import br.com.muniz.leonardo.gestao_logistica.domain.enums.DriverStatus;

import java.util.UUID;

public class Driver {
    private UUID id;
    private String name;
    private Integer cnh;
    private String plate;
    private DriverStatus status;
    private User user;

    public Driver() {
    }

    public Driver(UUID id, String name, Integer cnh, String plate, DriverStatus status, User user) {
        this.id = id;
        this.name = name;
        this.cnh = cnh;
        this.plate = plate;
        this.status = status;
        this.user = user;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCnh() {
        return cnh;
    }

    public void setCnh(Integer cnh) {
        this.cnh = cnh;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public void setStatus(DriverStatus status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

package com.example.demo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.Date;

@Entity
public class Device {
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 3, max = 50)

    private String name;

    @NotNull
    @Size(min = 2, max = 30)
    private String brand;


    @Enumerated(EnumType.STRING)
    private DeviceState state;

    private Long creationTime;

    public Device(String deviceName, String deviceBrand, DeviceState deviceState, Long deviceCreationTime) {
        this.name = deviceName;
        this.brand = deviceBrand;
        this.state = deviceState;
        this.creationTime = deviceCreationTime;
    }

    public Device(Long id, String deviceName, String deviceBrand, DeviceState deviceState, Long deviceCreationTime) {
        this.id = id;
        this.name = deviceName;
        this.brand = deviceBrand;
        this.state = deviceState;
        this.creationTime = deviceCreationTime;
    }

    public Device(Long id, String deviceName, String deviceBrand, DeviceState deviceState) {
        this.id = id;
        this.name = deviceName;
        this.brand = deviceBrand;
        this.state = deviceState;

    }


    public Device() {

    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String deviceName) {
        this.name = deviceName;
    }

    public void setBrand(String deviceBrand) {
        this.brand = deviceBrand;
    }

    public void setState(DeviceState deviceState) {
        this.state = deviceState;
    }

    public void setCreationTime(Long deviceCreationTime) {
        this.creationTime = deviceCreationTime;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public DeviceState getState() {
        return state;
    }

    public Long getCreationTime() {
        return creationTime;
    }
}

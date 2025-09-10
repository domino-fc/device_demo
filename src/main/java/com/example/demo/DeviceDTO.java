package com.example.demo;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class DeviceDTO {

    private String name;
    private String brand;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private DeviceState state;

    public DeviceDTO(){};

    public DeviceDTO(String deviceName, String deviceBrand, DeviceState deviceState) {
        this.name = deviceName;
        this.brand = deviceBrand;
        this.state = deviceState;

    }



    public String getName() {
        return name;
    }

    public void setName(String deviceName) {
        this.name = deviceName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String deviceBrand) {
        this.brand = deviceBrand;
    }


    public DeviceState getState() {
        return state;
    }

    public void setState(DeviceState deviceState) {
        this.state = deviceState;
    }
}

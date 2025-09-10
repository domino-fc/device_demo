package com.example.demo;

public class DeviceIdDTO extends DeviceDTO{

    private Long id;


    public Long getId() {
        return id;
    }

    public void setId(Long deviceId) {
        this.id = deviceId;
    }

    public DeviceIdDTO(Long deviceId, String deviceName, String deviceBrand, DeviceState deviceState) {
        super(deviceName ,deviceBrand , deviceState);
        this.id = deviceId;
    }
}

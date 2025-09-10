package com.example.demo;

public class DeviceCreationTimeAndIdDTO extends DeviceIdDTO{

    private Long creationTime;

    public Long getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(Long deviceCreationTime) {
        this.creationTime = deviceCreationTime;
    }

    public DeviceCreationTimeAndIdDTO(Long deviceId, String deviceName, String deviceBrand, DeviceState deviceState, Long creationTime) {
        super(deviceId, deviceName, deviceBrand, deviceState);
        this.creationTime = creationTime;
    }
}

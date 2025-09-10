package com.example.demo;


import jakarta.transaction.Transaction;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import javax.management.Query;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class DBService {

    private final DeviceRepository deviceRepository;


    public DBService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public Device saveDevice(String name, String brand, DeviceState state){

        Instant instant = Instant.now();
        long timeStampMillis = instant.toEpochMilli();

        Device device = deviceRepository.save(new Device(name, brand,state,Long.valueOf(timeStampMillis)));
        Device updatedDevice = retrieveDevice(device.getId());

        return updatedDevice;




    }

    public Device retrieveDevice(Long id){

        Optional<Device> device = deviceRepository.findById(id);

        if (device.isEmpty())
            return new Device();
        else
            return device.get();

    }

    public List<Device> retrieveAllDevices(){

        List<Device> devices = null;
        devices = deviceRepository.findAll();

        return  devices;
    }

    public List<Device> retrieveDevicesByBrand(String brand){

        List<Device> devices = null;
        devices = deviceRepository.findByBrand(brand);

        return  devices;


    }

    public Device updateDevice(Long id, String name, String brand, DeviceState state){

        Device device = deviceRepository.getById(id);
        device.setName(name);
        device.setBrand(brand);
        device.setState(state);
        deviceRepository.save(device);

        Device updatedDevice = retrieveDevice(id);

        System.out.println(updatedDevice.getName());
        return updatedDevice;
    }

    public void deleteDevice(Long id){

        deviceRepository.deleteDevice(id);
    }

}

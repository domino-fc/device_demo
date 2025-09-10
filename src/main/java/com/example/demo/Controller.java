package com.example.demo;



import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/devices")
public class Controller {

    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    private final MainService mainService;


    public Controller(MainService mainService) {
        this.mainService = mainService;
    }

    @PostMapping()
    public ResponseEntity<DeviceCreationTimeAndIdDTO> createDevice(@Valid @RequestBody DeviceDTO deviceDTO) {

        return ResponseEntity.ok(mainService.createDevice(deviceDTO));
    }

    @GetMapping("/{deviceId}")
    public ResponseEntity<DeviceCreationTimeAndIdDTO> getDevice(@PathVariable Long deviceId) {

        return ResponseEntity.ok(mainService.retrieveDevice(deviceId));

    }

    @GetMapping()
    public ResponseEntity<List<DeviceCreationTimeAndIdDTO>> getAllDevices() {

        return ResponseEntity.ok(mainService.retrieveAllDevices());
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<DeviceCreationTimeAndIdDTO>> getDevicesByBrand(@PathVariable String brand) {

        return ResponseEntity.ok(mainService.retrieveDevicesByBrand(brand));
    }

    @PatchMapping()
    public ResponseEntity<DeviceCreationTimeAndIdDTO> patch(@Valid @RequestBody DeviceIdDTO deviceDTO) {

        return ResponseEntity.ok(mainService.updateDevice(deviceDTO));

    }

    @DeleteMapping("/{deviceId}")
    public ResponseEntity<Void> deleteDevice(@PathVariable Long deviceId) {

        mainService.deleteDevice(deviceId);
        return ResponseEntity.ok().build();

    }
}

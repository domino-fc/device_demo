package com.example.demo;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MainService {

	private static final Logger LOG = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());
	private final DBService dbService;

	public MainService(DBService dbService) {

        this.dbService = dbService;
    }

	public DeviceCreationTimeAndIdDTO createDevice(DeviceDTO deviceDTO) {

		return toDeviceDTO(dbService.saveDevice(deviceDTO.getName(), deviceDTO.getBrand(), deviceDTO.getState()));

    }

	public DeviceCreationTimeAndIdDTO retrieveDevice(Long id) {

		return toDeviceDTO(dbService.retrieveDevice(id));
	}

	public List<DeviceCreationTimeAndIdDTO> retrieveAllDevices() {

		List<Device> devices = dbService.retrieveAllDevices();
		return (devices.stream().map(this::toDeviceDTO).collect(Collectors.toList()));

	}

	public List<DeviceCreationTimeAndIdDTO> retrieveDevicesByBrand(String brand) {

		List<Device> devices = dbService.retrieveDevicesByBrand(brand);
		return (devices.stream().map(this::toDeviceDTO).collect(Collectors.toList()));

	}

	public DeviceCreationTimeAndIdDTO updateDevice(DeviceIdDTO deviceIdDTO) {

		if (!isDeviceInUse(deviceIdDTO.getId()))
			return toDeviceDTO(dbService.updateDevice(deviceIdDTO.getId(), deviceIdDTO.getName(), deviceIdDTO.getBrand(),
					deviceIdDTO.getState()));
		else
			return toDeviceDTO(new Device());

	}

	public void deleteDevice(Long id) {

		if (!isDeviceInUse(id))
			dbService.deleteDevice(id);

	}

	private boolean isDeviceInUse(Long id) {

		if(dbService.retrieveDevice(id).getState() == DeviceState.IN_USE)
			return true ;

		return false;

	}

	private DeviceCreationTimeAndIdDTO toDeviceDTO(Device device) {

		return new DeviceCreationTimeAndIdDTO(device.getId(),device.getName(), device.getBrand(),
				device.getState(), device.getCreationTime());

	}
}
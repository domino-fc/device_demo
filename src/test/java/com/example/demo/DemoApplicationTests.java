package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

//@SpringBootTest
@ExtendWith(MockitoExtension.class)
class DemoApplicationTests {

	@Mock
	private DBService dbService;

	private MainService mainService;
	private Controller controller;

	@BeforeEach
	void setUp() {
		mainService = new MainService(dbService);
		controller = new Controller(mainService);

	}

	@Test
	void shouldReturnDeviceDetailsWhenCreateDeviceIsCalled() throws Exception {

		DeviceDTO deviceDTO = new DeviceDTO("Name", "Brand" ,DeviceState.IN_USE);

		when(dbService.saveDevice(deviceDTO.getName() , deviceDTO.getBrand(),
				deviceDTO.getState())).thenReturn(new Device(1L,deviceDTO.getName() , deviceDTO.getBrand(),
				deviceDTO.getState(),12345678L));

		ResponseEntity<DeviceCreationTimeAndIdDTO> response = controller.createDevice(deviceDTO);

		assertEquals(response.getBody().getId(), 1L);
		assertEquals(response.getBody().getName(), deviceDTO.getName());
		assertEquals(response.getBody().getBrand(), deviceDTO.getBrand());
		assertEquals(response.getBody().getState(), deviceDTO.getState());
		assertEquals(response.getBody().getCreationTime(), 12345678L);

		verify(dbService, times(1)).saveDevice(deviceDTO.getName() , deviceDTO.getBrand(), deviceDTO.getState());

		assertEquals(HttpStatus.OK, response.getStatusCode());
	}

	@Test
	void shouldReturnDeviceDetailsWhenGetDeviceIsCalled() throws Exception {

		when(dbService.retrieveDevice(anyLong())).thenReturn(new Device(1L,"name" , "brand",
				DeviceState.IN_USE,12345678L));

		ResponseEntity<DeviceCreationTimeAndIdDTO> response = controller.getDevice(1L);

		assertEquals(response.getBody().getId(), 1L);
		assertEquals(response.getBody().getName(), "name");
		assertEquals(response.getBody().getBrand(), "brand");
		assertEquals(response.getBody().getState(), DeviceState.IN_USE);
		assertEquals(response.getBody().getCreationTime(), 12345678L);

		verify(dbService, times(1)).retrieveDevice(anyLong());

		assertEquals(HttpStatus.OK, response.getStatusCode());
	}

	@Test
	void shouldReturnDevicesDetailsWhenGetAllDevicesIsCalled() throws Exception {

		List<Device> devicesToReturn = new ArrayList<Device>();
		Device device1 = new Device(1L,"name1" , "brand",DeviceState.IN_USE,
				12345678L);
		Device device2 = new Device(2L,"name2" , "brand",DeviceState.IN_USE,
				12345679L);
		Device device3 = new Device(3L,"name3" , "brand",DeviceState.IN_USE,
				12345690L);

		devicesToReturn.add(device1);
		devicesToReturn.add(device2);
		devicesToReturn.add(device3);

		when(dbService.retrieveAllDevices()).thenReturn(devicesToReturn);

		ResponseEntity<List<DeviceCreationTimeAndIdDTO>> response = controller.getAllDevices();

		assertEquals(response.getBody().get(0).getId(), 1L);
		assertEquals(response.getBody().get(0).getName(), "name1");
		assertEquals(response.getBody().get(0).getBrand(), "brand");
		assertEquals(response.getBody().get(0).getState(), DeviceState.IN_USE);
		assertEquals(response.getBody().get(0).getCreationTime(), 12345678L);

		assertEquals(response.getBody().get(1).getId(), 2L);
		assertEquals(response.getBody().get(1).getName(), "name2");
		assertEquals(response.getBody().get(1).getBrand(), "brand");
		assertEquals(response.getBody().get(1).getState(), DeviceState.IN_USE);
		assertEquals(response.getBody().get(1).getCreationTime(), 12345679L);

		assertEquals(response.getBody().get(2).getId(), 3L);
		assertEquals(response.getBody().get(2).getName(), "name3");
		assertEquals(response.getBody().get(2).getBrand(), "brand");
		assertEquals(response.getBody().get(2).getState(), DeviceState.IN_USE);
		assertEquals(response.getBody().get(2).getCreationTime(), 12345690L);

		verify(dbService, times(1)).retrieveAllDevices();

		assertEquals(HttpStatus.OK, response.getStatusCode());
	}

	@Test
	void shouldReturnDevicesDetailsWhenGetDevicesByBrandIsCalled() throws Exception {

		List<Device> devicesToReturn = new ArrayList<Device>();
		Device device1 = new Device(1L, "name1", "brand", DeviceState.IN_USE,
				12345678L);
		Device device2 = new Device(2L, "name2", "brand", DeviceState.IN_USE,
				12345679L);

		devicesToReturn.add(device1);
		devicesToReturn.add(device2);

		when(dbService.retrieveDevicesByBrand("brand")).thenReturn(devicesToReturn);

		ResponseEntity<List<DeviceCreationTimeAndIdDTO>> response = controller.getDevicesByBrand("brand");

		assertEquals(response.getBody().get(0).getId(), 1L);
		assertEquals(response.getBody().get(0).getName(), "name1");
		assertEquals(response.getBody().get(0).getBrand(), "brand");
		assertEquals(response.getBody().get(0).getState(), DeviceState.IN_USE);
		assertEquals(response.getBody().get(0).getCreationTime(), 12345678L);

		assertEquals(response.getBody().get(1).getId(), 2L);
		assertEquals(response.getBody().get(1).getName(), "name2");
		assertEquals(response.getBody().get(1).getBrand(), "brand");
		assertEquals(response.getBody().get(1).getState(), DeviceState.IN_USE);
		assertEquals(response.getBody().get(1).getCreationTime(), 12345679L);

		verify(dbService, times(1)).retrieveDevicesByBrand("brand");

		assertEquals(HttpStatus.OK, response.getStatusCode());
	}

}

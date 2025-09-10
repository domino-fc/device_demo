## How to run
* mvn clean package
* docker compose up

## API calls
### 1.create device
#### POST http://127.0.0.1:8090/devices
#### request body:
 {  
 "name": "devicename",  
 "brand": "brand",  
 "state": "AVAILABLE"  
 }
#### expected result:
{
"creationTime": 1757521108342,  
"name": "devicename7",  
"brand": "no_name7",  
"state": "AVAILABLE",  
"id": 1  
}

### 2.retreve device
#### GET http://127.0.0.1:8090/devices/{deviceId}
#### expected result:
{  
"creationTime": 1757521108342,  
"name": "devicename",  
"brand": "no_name",  
"state": "AVAILABLE",  
"id": 1  
}

### 3.retrieve all devices
#### GET http://127.0.0.1:8090/devices
#### expected result:
[{  
"creationTime": 1757521108342,  
"name": "devicename",  
"brand": "no_name",  
"state": "AVAILABLE",  
"id": 1  
},  
{  
"creationTime": 1757521402931,  
"name": "devicename",  
"brand": "no_name",  
"state": "AVAILABLE",  
"id": 2  
}]  

### 4.retrieve devices by brand
#### GET http://127.0.0.1:8090/devices/brand/{brand}
#### expected result:
[{  
"creationTime": 1757521108342,  
"name": "devicename",  
"brand": "no_name",  
"state": "AVAILABLE",  
"id": 1  
},  
{  
"creationTime": 1757521402931,  
"name": "devicename",  
"brand": "no_name",  
"state": "AVAILABLE",  
"id": 2  
}]

### 5.update device
#### PATCH http://127.0.0.1:8090/devices
#### request body:
{  
"deviceId": "1",  
"deviceName": "devicename_xxx",  
"deviceBrand": "no_name",  
"deviceState": "AVAILABLE"  
}  
#### expected result:
{  
"creationTime": 1757521108342,  
"name": "devicename_xxx",  
"brand": "no_name2",  
"state": "AVAILABLE",  
"id": 1  
}  

### 6.remove device
#### DELETE http://127.0.0.1:8090/devices/{deviceId}



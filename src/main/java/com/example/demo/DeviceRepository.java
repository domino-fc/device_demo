package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DeviceRepository extends JpaRepository<Device, Long> {

    List<Device> findByBrand(String brand);
    @Modifying
    @Query("DELETE FROM Device WHERE id = :id")
    void deleteDevice(@Param("id") Long id);

}

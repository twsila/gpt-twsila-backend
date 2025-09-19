package com.twsila.persistence.repository;

import com.twsila.common.entity.Driver;
import com.twsila.common.entity.DriverAcquisition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DriverAcquisitionRepository extends JpaRepository<DriverAcquisition, Long> {

    @Query("SELECT da.driver FROM DriverAcquisition da WHERE da.businessOwner.id = ?1 and da.driverAcquisitionEnum = 'PENDING' ")
    List<Driver> findPendingDriversByBusinessOwner(Long businessOwnerId);

    @Query("SELECT da FROM DriverAcquisition da WHERE da.driver.id = ?1 and da.driverAcquisitionEnum = 'PENDING' ")
    List<DriverAcquisition> findPendingByDriver(Long driverId);

    @Query("SELECT da FROM DriverAcquisition da WHERE da.businessOwner.id = ?1 AND da.driver.id = ?2")
    Optional<DriverAcquisition> findByBusinessOwnerAndDriver(Long businessOwner, Long driver);
}

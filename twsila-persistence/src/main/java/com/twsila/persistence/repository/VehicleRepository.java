package com.twsila.persistence.repository;

import com.twsila.common.entity.related_entity.VehicleType;
import com.twsila.common.enums.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleType, Long> {
    List<VehicleType> findByServiceType(ServiceType serviceType);
}

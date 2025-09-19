package com.twsila.persistence.repository;

import com.twsila.common.entity.related_entity.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleTypeRepository extends JpaRepository<VehicleType,Long> {
}

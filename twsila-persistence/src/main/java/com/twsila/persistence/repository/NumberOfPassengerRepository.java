package com.twsila.persistence.repository;

import com.twsila.common.entity.related_entity.NumberOfPassengers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NumberOfPassengerRepository extends JpaRepository<NumberOfPassengers,Long> {
}

package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.DriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverStatusRepository extends JpaRepository<DriverStatus, Long> {
}

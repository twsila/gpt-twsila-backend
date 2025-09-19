package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.DriverAcquisitionLookup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverAcquisitionLookupRepository extends JpaRepository<DriverAcquisitionLookup, Long> {
}

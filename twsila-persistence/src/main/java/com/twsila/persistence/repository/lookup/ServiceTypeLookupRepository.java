package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.ServiceTypeLookup;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceTypeLookupRepository extends JpaRepository<ServiceTypeLookup, Long> {
}

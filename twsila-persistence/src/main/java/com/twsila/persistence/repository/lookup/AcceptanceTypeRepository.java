package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.AcceptanceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcceptanceTypeRepository extends JpaRepository<AcceptanceType, Long> {
}

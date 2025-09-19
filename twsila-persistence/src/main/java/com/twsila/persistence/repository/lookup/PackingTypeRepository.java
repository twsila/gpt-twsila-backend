package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.PackingType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PackingTypeRepository extends JpaRepository<PackingType, Long> {
}

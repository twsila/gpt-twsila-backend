package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.ShippingType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShippingTypeRepository extends JpaRepository<ShippingType, Long> {
}

package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.related_entity.YearOfManufacture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface YearOfManufactureRepository extends JpaRepository<YearOfManufacture, Long> {
}

package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.TripModelType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TripModelTypeRepository extends JpaRepository<TripModelType, Long> {
}

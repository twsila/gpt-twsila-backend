package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TripStatusRepository extends JpaRepository<TripStatus, Long> {
}

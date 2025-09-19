package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.TankSize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TankSizeRepository extends JpaRepository<TankSize, Long> {
}

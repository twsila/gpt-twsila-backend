package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.FrozenType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FrozenTypeRepository extends JpaRepository<FrozenType, Long> {
}

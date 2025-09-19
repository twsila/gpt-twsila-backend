package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistrationStatusRepository extends JpaRepository<RegistrationStatus, Long> {
    RegistrationStatus findByValue(String status);
}

package com.twsila.persistence.repository;

import com.twsila.common.entity.BusinessOwner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessOwnerRepository extends JpaRepository<BusinessOwner, Long> {
    Optional<BusinessOwner> findByMobile(String mobile);
    boolean existsByMobileAndIsDeletedFalse(String mobile);
}

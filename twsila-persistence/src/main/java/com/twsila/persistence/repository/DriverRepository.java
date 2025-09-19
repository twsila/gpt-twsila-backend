package com.twsila.persistence.repository;

import com.twsila.common.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    @Query(value = "SELECT d FROM Driver d WHERE d.id = ?1")
    Optional<Driver> findDriverById(Long id);

    Optional<Driver> findByMobile(String mobile);
    boolean existsByMobileAndIsDeletedFalse(String mobile);

    @Query("SELECT d FROM Driver d WHERE d.businessOwnerId is null and d.mobile like ?1 ")
    List<Driver> findDriversNotInNetworkByMobileLike(String mobile);

    @Query("SELECT d FROM Driver d WHERE d.businessOwnerId = ?1 ")
    List<Driver> findByBusinessOwner(Long businessOwnerId);
}

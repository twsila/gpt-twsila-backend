package com.twsila.persistence.repository;

import com.twsila.common.entity.deviceentity.MobileUserDevice;

import com.twsila.common.enums.UserType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.Query;

public interface MobileUserDeviceRepository extends JpaRepository<MobileUserDevice, Long> {
    Optional<MobileUserDevice> findByRegistrationIdAndUserId(String registrationId, Long userId);

//    @Query(value = "SELECT md.registrationId from MobileUserDevice md where ?3 = true or md.userId in (?1) and md.userType = ?2 ")
    @Query(value = "SELECT td.mobileUserDevice.registrationId from TokenDetails td where ?3 = true or td.userId in (?1) and td.userType = ?2 ")
    Set<String> findByUserIdsAndUserType(Set<Long> userIds, UserType userType, boolean toAllUsers);
}

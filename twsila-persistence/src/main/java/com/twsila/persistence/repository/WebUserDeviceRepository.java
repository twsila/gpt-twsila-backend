package com.twsila.persistence.repository;

import com.twsila.common.entity.deviceentity.WebUserDevice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface WebUserDeviceRepository extends JpaRepository<WebUserDevice, Long> {
  @Query(value = "SELECT ud from WebUserDevice ud where ud.userId=?1 and ud.userAgent=?2")
  Optional<WebUserDevice> findByUserIdAndUserAgent(Long userId, String userAgent);
}

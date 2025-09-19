package com.twsila.security.authentication.otp.repository;

import com.twsila.security.authentication.otp.entity.Otp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Long> {
    @Query(value = "SELECT * FROM otp WHERE mobile = ?1 ORDER BY created_at DESC LIMIT 1", nativeQuery = true)
    Optional<Otp> findLatestByMobile(String mobile);
}

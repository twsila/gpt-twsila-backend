package com.twsila.security.authentication.repository;

import com.twsila.security.authentication.entity.TokenDetails;
import com.twsila.common.enums.UserType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface TokenDetailsRepository extends JpaRepository<TokenDetails, Long> {
    Optional<TokenDetails> findByRefreshToken(String refreshToken);
    Set<TokenDetails> findByUserIdAndUserType(Long userId, UserType userType);
    void deleteByUserIdAndUserType(Long userId, UserType userType);
}

package com.twsila.security.authentication.repository;

import com.twsila.security.authentication.entity.TokenBlacklist;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TokenBlacklistRepository extends JpaRepository<TokenBlacklist, Long> {
    @Modifying
    @Transactional
    @Query("delete from TokenBlacklist t where t.creationDate < ?1")
    void deleteOldToken(String timestampXDaysAgo);
}

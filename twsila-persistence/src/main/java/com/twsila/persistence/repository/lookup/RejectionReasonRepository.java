package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.RejectionReason;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RejectionReasonRepository extends JpaRepository<RejectionReason, Long> {
}

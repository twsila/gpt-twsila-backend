package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.SubmitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubmitStatusRepository extends JpaRepository<SubmitStatus, Long> {
}

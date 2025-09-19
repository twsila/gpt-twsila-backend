package com.twsila.persistence.repository.lookup;

import com.twsila.common.entity.lookup.AllowedEndpoint;
import com.twsila.common.enums.UserType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AllowedEndpointRepository extends JpaRepository<AllowedEndpoint, Long> {
    List<AllowedEndpoint> findByUserTypeAndIsAllowedTrue(UserType userType);
}

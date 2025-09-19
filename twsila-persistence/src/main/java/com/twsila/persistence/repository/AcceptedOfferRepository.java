package com.twsila.persistence.repository;

import com.twsila.common.entity.offer.AcceptedOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcceptedOfferRepository  extends JpaRepository<AcceptedOffer, Long> {
}

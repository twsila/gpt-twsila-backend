package com.twsila.persistence.repository;

import com.twsila.common.entity.Driver;
import com.twsila.common.entity.offer.Offer;
import com.twsila.common.enums.AcceptanceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface OfferRepository extends JpaRepository<Offer, Long> {
    @Query(value = "SELECT o FROM Offer o WHERE o.driver.id =?1 AND o.acceptanceStatus =?2 order by o.creationDate desc")
    Optional<List<Offer>> findAllByDriverAndAcceptanceStatusIsProposed(Long driver, AcceptanceType acceptanceType);

    @Query(value = "SELECT o.driver FROM Offer o WHERE o.trip.id =?1 and o.acceptanceStatus <> 'EXPIRED' order by o.creationDate desc")
    List<Driver> findAllByTripId(Long tripId);

    @Query(value = "SELECT o FROM Offer o WHERE o.driver.id =?1 AND o.trip.launchDate IS NOT NULL order by o.creationDate desc")
    Optional<List<Offer>> findAllByDriverIdAndTripDateIsNotNull(Long driverId);

    @Query(value = "SELECT o FROM Offer o WHERE o.trip.passenger.passengerId =?1 AND o.trip.launchDate >=CURRENT_DATE or o.trip.launchDate IS NULL order by o.creationDate desc")
    List<Offer> findAllScheduledAndTodayTripsByPassengerId(Long passengerId);

    @Query(value = "SELECT o FROM Offer o WHERE o.driver.id =?1 AND o.trip.launchDate IS NULL OR o.trip.launchDate = CURRENT_DATE order by o.creationDate desc")
    Optional<List<Offer>> findAllByDriverIdAndTripDateIsNullOrToday(Long driverId);

    @Query(value = "SELECT o FROM Offer o WHERE o.driver.id =?1 AND o.trip.launchDate IS NULL OR o.trip.launchDate < CURRENT_DATE order by o.creationDate desc")
    Optional<List<Offer>> findOldTrips(Long driverId);

    @Query(value = "SELECT o FROM Offer o WHERE o.trip.passenger.passengerId =?1 AND o.trip.launchDate IS NULL OR o.trip.launchDate < CURRENT_DATE order by o.creationDate desc")
    Optional<List<Offer>> findOldTripsByPassengerId(Long passengerId);

    @Query(value = "SELECT o FROM Offer o WHERE o.driver.id =?1 AND o.trip.id =?2 order by o.creationDate desc")
    Optional<Offer> findByDriverAndTripId(Long driver, Long tripId);

    @Query(value = "SELECT o.id FROM Offer o WHERE o.driver.id =?1 AND o.trip.id =?2")
    Set<Long> findAllIdsByDriverIdAndTripId(Long driver, Long tripId);

    @Query(value = "SELECT o FROM Offer o WHERE o.businessOwnerId =?1 AND o.trip.id =?2 order by o.creationDate desc")
    Optional<Offer> findByBusinessAndTripId(Long businessOwner, Long tripId);

    @Query(value = " SELECT o FROM Offer o WHERE o.trip.id = ?1 order by o.creationDate desc ")
    List<Offer> findAllOffersByTripId(Long tripId);
}

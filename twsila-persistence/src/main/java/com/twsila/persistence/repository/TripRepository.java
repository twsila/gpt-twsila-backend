package com.twsila.persistence.repository;

import com.twsila.common.entity.trip.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    @Query(value = "SELECT t from Trip t WHERE t.tripStatus<>'DRAFTED' and t.acceptedOffer IS NULL and t.offers IS NOT EMPTY")
    List<Trip>findAllNotDraftTrips();
    @Query(value = "SELECT t from Trip t WHERE t.tripStatus = 'WAITING_FOR_PAYMENT' OR (t.tripStatus<>'DRAFTED' AND t.acceptedOffer IS NULL)")
    List<Trip> findAllWaitingForPaymentTripsORNotDraftTripsAndNotOffered();

    @Query(value= "SELECT t from Trip t where t.id = ?1")
    Optional<Trip> findTripById(Long id);
    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer IS NULL AND t.launchDate IS NOT NULL AND t.launchDate > CURRENT_DATE AND t.tripStatus<>'DRAFTED' order by t.creationDate desc")
    List<Trip> findByDateIsNotNullOrderByCreationDateDesc();

    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer IS NULL AND(t.launchDate IS NULL OR t.launchDate = CURRENT_DATE)AND t.tripStatus<>'DRAFTED' order by t.creationDate desc")
    List<Trip>findAllTripsToday();

    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer.offer.driver.id=?1 AND t.launchDate IS NOT NULL AND t.launchDate > CURRENT_DATE AND t.tripStatus in ('READY_FOR_TAKEOFF') order by t.creationDate desc")
    List<Trip> findAcceptedScheduledTrips(Long driverId);
    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer.offer.businessOwnerId=?1 AND (t.launchDate IS NOT NULL AND t.launchDate >  CURRENT_DATE)AND t.tripStatus<>'DRAFTED' order by t.creationDate desc")
    List<Trip> findAcceptedScheduledTripsByBO(Long driverId);
    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer.offer.driver.id=?1  AND(t.launchDate IS NULL OR t.launchDate = CURRENT_DATE) AND t.tripStatus IN ('READY_FOR_TAKEOFF', 'HEADING_TO_PICKUP_POINT', 'ARRIVED_TO_PICKUP_POINT', 'HEADING_TO_DESTINATION') order by t.creationDate desc")
    List<Trip>findAllAcceptedTripsToday(Long driverId);
    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer.offer.businessOwnerId=?1  AND(t.launchDate IS NULL OR t.launchDate = CURRENT_DATE) AND t.tripStatus IN ('READY_FOR_TAKEOFF', 'HEADING_TO_PICKUP_POINT', 'ARRIVED_TO_PICKUP_POINT', 'HEADING_TO_DESTINATION') order by t.creationDate desc")
    List<Trip>findAllAcceptedTripsTodayBO(Long driverId);
    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer.offer.driver.id=?1 AND (t.tripStatus IN ('TRIP_COMPLETED', 'TRIP_CANCELLED') OR t.launchDate < CURRENT_DATE) order by t.creationDate desc")
    List<Trip>findOldTrips(Long driverId);
    @Query(value = "SELECT t FROM Trip t WHERE t.acceptedOffer.offer.businessOwnerId = ?1 AND (t.tripStatus IN ('TRIP_COMPLETED', 'TRIP_CANCELLED') OR t.launchDate < CURRENT_DATE) order by t.creationDate desc")
    List<Trip>findOldTripsBO(Long businessOwnerId);
    @Query(value = "SELECT t FROM Trip t WHERE t.passenger.passengerId = ?1 and t.tripStatus!='TRIP_CANCELLED' or t.tripStatus!='TRIP_COMPLETED' or t.tripStatus<>'DRAFTED' order by t.creationDate desc")
    List<Trip> findByPassengerId(Long passengerId);
    @Query(value = "SELECT t FROM Trip t WHERE t.passenger.passengerId = ?1 and t.tripStatus = 'DRAFTED'")
    Optional<Trip> findDraftedTrip(Long passengerId);
    @Query(value = "SELECT t FROM Trip t WHERE t.passenger.passengerId = ?1 AND t.tripStatus NOT IN ('TRIP_COMPLETED', 'TRIP_CANCELLED', 'DRAFTED') AND (t.launchDate IS NULL OR t.launchDate >= CURRENT_DATE)  order by t.creationDate desc")
    List<Trip> findScheduledTripsByPassengerId(Long passengerId);
    @Query(value = "SELECT t FROM Trip t WHERE t.passenger.passengerId = ?1 AND (t.tripStatus IN ('TRIP_COMPLETED', 'TRIP_CANCELLED') OR t.launchDate < CURRENT_DATE) order by t.creationDate desc")
    List<Trip> findOldTripsByPassengerId(Long passengerId);

}

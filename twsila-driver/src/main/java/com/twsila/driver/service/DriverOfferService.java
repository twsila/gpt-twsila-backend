package com.twsila.driver.service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.constant.PassengerAppNotificationBody;
import com.twsila.common.constant.PassengerAppNotificationTitle;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.dto.SelectTripRequestDto;
import com.twsila.common.dto.SelectTripResponseDto;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.trip.mapper.TripMapper;
import com.twsila.persistence.repository.TripRepository;
import com.twsila.persistence.service.NotificationService;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.offer.AcceptedOffer;
import com.twsila.common.entity.offer.Offer;
import com.twsila.persistence.repository.AcceptedOfferRepository;
import com.twsila.persistence.repository.OfferRepository;
import com.twsila.common.entity.trip.Trip;
import com.twsila.common.enums.AcceptanceType;
import com.twsila.common.enums.TripModelType;
import com.twsila.common.enums.TripStatus;
import com.twsila.trip.service.TripService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.twsila.common.util.TwsilaUtils.filterAndSortForDriver;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class DriverOfferService {
    private final OfferRepository offerRepository;
    private final DriverService driverService;
    private final TripService tripService;
    private final TripRepository tripRepository;
    private final AcceptedOfferRepository acceptedOfferRepository;
    private final NotificationService notificationService;
    private final TripMapper tripMapper;

    public Offer addOffer(BasicTripDto basicTripDto) throws FirebaseMessagingException {

        Driver driver = driverService.findById(basicTripDto.getUserId());
        Trip trip = tripService.findByIdOrElseThrow(basicTripDto.getTripId(), TwsilaErrorCodes.TRIP_NOT_FOUND);
        trip.setTripStatus(TripStatus.TRIP_IN_NEGOTIATION);
        Offer offer = Offer.builder()
                .trip(trip)
                .driver(driver)
                .driverOffer(basicTripDto.getDriverOffer())
                .acceptanceStatus(AcceptanceType.PROPOSED)
                .build();
        offerRepository.deleteAllById(offerRepository.findAllIdsByDriverIdAndTripId(driver.getId(), trip.getId()));
        offer = offerRepository.save(offer);
        trip.getOffers().add(offer);
        tripRepository.save(trip);
        notificationService.sendNotificationToPassengerApp(
                Collections.singleton(trip.getPassenger().getPassengerId()),
                PassengerAppNotificationTitle.OFFER_ADDED,
                PassengerAppNotificationBody.OFFER_ADDED);
        return offer;
    }

    public void addAcceptedOffer(BasicTripDto basicTripDto) throws FirebaseMessagingException {

        Driver driver = driverService.findById(basicTripDto.getUserId());
        Trip trip = tripService.findByIdOrElseThrow(basicTripDto.getTripId(), TwsilaErrorCodes.TRIP_NOT_FOUND);
        Offer offer = Offer.builder()
                .trip(trip)
                .driver(driver)
                .driverOffer(basicTripDto.getDriverOffer())
                .businessOwnerId(basicTripDto.getBusinessOwnerId())
                .acceptanceStatus(AcceptanceType.ACCEPTED)
                .build();
        offer = offerRepository.save(offer);
        trip.getOffers().add(offer);
        tripRepository.save(trip);
        //populateAcceptedOffer(trip, offer);

        notificationService.sendNotificationToPassengerApp(
                Collections.singleton(trip.getPassenger().getPassengerId()),
                PassengerAppNotificationTitle.OFFER_ACCEPTED,
                PassengerAppNotificationBody.OFFER_ACCEPTED);
    }

    private void populateAcceptedOffer(Trip trip, Offer offer) {
        AcceptedOffer acceptedOffer = AcceptedOffer.builder()
                .trip(trip)
                .offer(offer)
                .build();
        acceptedOfferRepository.save(acceptedOffer);
        trip.setAcceptedOffer(acceptedOffer);
        tripRepository.save(trip);
    }

    public void acceptOffer(BasicTripDto basicTripDto) throws Exception {
        Trip trip = tripService.findByIdOrElseThrow(basicTripDto.getTripId(), TwsilaErrorCodes.TRIP_NOT_FOUND);
        trip.setTripStatus(TripStatus.WAITING_FOR_PAYMENT);
        Optional<Offer> offerOptional = offerRepository.findByDriverAndTripId(basicTripDto.getUserId(), trip.getId());
        if (offerOptional.isPresent()) {
            Offer offer = offerOptional.get();
            offer.setAcceptanceStatus(AcceptanceType.ACCEPTED);
            offerRepository.save(offer);
            //populateAcceptedOffer(trip, offer);

            notificationService.sendNotificationToPassengerApp(
                    Collections.singleton(trip.getPassenger().getPassengerId()),
                    PassengerAppNotificationTitle.OFFER_ACCEPTED,
                    PassengerAppNotificationBody.OFFER_ACCEPTED);
        } else {
            addAcceptedOffer(basicTripDto);
        }
    }

    public List<SelectTripResponseDto> selectTrip(SelectTripRequestDto selectTripRequestDto) {
        TripModelType tripModelType =  selectTripRequestDto.getTripModelType();
        List<SelectTripResponseDto> trips = switch (tripModelType) {
            case SCHEDULED_TRIPS -> tripService.findScheduledTrips().stream()
                    .map(tripMapper::fromEntityToSelectTripResponseDto)
                    .map(a -> tripMapper.getDriverRelatedTrips(a, selectTripRequestDto.getUserId()))
                    .collect(Collectors.toList());
            case ALL_TRIPS -> tripService.findAllAndNotOffered().stream()
                    .map(tripMapper::fromEntityToSelectTripResponseDto)
                    .map(a -> tripMapper.getDriverRelatedTrips(a, selectTripRequestDto.getUserId()))
                    .collect(Collectors.toList());
            case OFFERED_TRIPS -> tripRepository.findAll().stream()
                    .map(tripMapper::fromEntityToSelectTripResponseDto)
                    .map(a -> tripMapper.getDriverRelatedTrips(a, selectTripRequestDto.getUserId()))
                    .collect(Collectors.toList());
            case TODAY_TRIPS -> tripService.findTodayTrips().stream()
                    .map(tripMapper::fromEntityToSelectTripResponseDto)
                    .map(a -> tripMapper.getDriverRelatedTrips(a, selectTripRequestDto.getUserId()))
                    .collect(Collectors.toList());
            default -> null;
        };
        assert trips != null;
        return filterAndSortForDriver(trips, selectTripRequestDto, driverService.findById(selectTripRequestDto.getUserId()));
    }

    public List<SelectTripResponseDto> selectMyTrips(SelectTripRequestDto selectTripRequestDto) {
        TripModelType tripModelType = selectTripRequestDto.getTripModelType();
        List<SelectTripResponseDto> trips =  switch (tripModelType) {
            case SCHEDULED_TRIPS -> tripService.findAcceptedScheduledTrips(selectTripRequestDto.getUserId()).stream()
                    .map(tripMapper::fromEntityToSelectTripResponseDto)
                    .map(a -> tripMapper.getDriverRelatedTrips(a, selectTripRequestDto.getUserId()))
                    .collect(Collectors.toList());
            case OLD_TRIPS -> tripService.findOldTrips(selectTripRequestDto.getUserId()).stream()
                    .map(tripMapper::fromEntityToSelectTripResponseDto)
                    .map(a -> tripMapper.getDriverRelatedTrips(a, selectTripRequestDto.getUserId()))
                    .collect(Collectors.toList());
            case TODAY_TRIPS -> tripService.findAllAcceptedTripsToday(selectTripRequestDto.getUserId()).stream()
                    .map(tripMapper::fromEntityToSelectTripResponseDto)
                    .map(a -> tripMapper.getDriverRelatedTrips(a, selectTripRequestDto.getUserId()))
                    .collect(Collectors.toList());
            default -> null;
        };

        assert trips != null;
        return filterAndSortForDriver(trips, selectTripRequestDto, driverService.findById(selectTripRequestDto.getUserId()));
    }
}

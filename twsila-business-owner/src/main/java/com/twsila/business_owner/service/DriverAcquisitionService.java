package com.twsila.business_owner.service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.constant.DriverAppNotificationBody;
import com.twsila.common.constant.DriverAppNotificationTitle;
import com.twsila.common.dto.*;
import com.twsila.common.enums.*;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.trip.mapper.TripMapper;
import com.twsila.persistence.repository.*;
import com.twsila.persistence.service.NotificationService;
import com.twsila.common.entity.BusinessOwner;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.DriverAcquisition;
import com.twsila.common.entity.offer.Offer;
import com.twsila.common.entity.trip.Trip;
import com.twsila.trip.service.TripService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DriverAcquisitionService {
    private final DriverAcquisitionRepository driverAcquisitionRepository;
    private final DriverRepository driverRepository;
    private final BusinessOwnerRepository businessOwnerRepository;
    private final BusinessOwnerOfferService businessOwnerOfferService;
    private final TripService tripService;
    private final TripRepository tripRepository;
    private final OfferRepository offerRepository;
    private final TripMapper tripMapper;
    private final NotificationService notificationService;

    public void addDriverRequest(DriverAcquisitionDto driverAcquisitionDto) throws FirebaseMessagingException {
        Long businessOwnerId = driverAcquisitionDto.getBusinessOwnerId();

        for(Long driverId: driverAcquisitionDto.getDriverIds()) {
            DriverAcquisition driverAcquisition = driverAcquisitionDto.fromDtoToEntity(findDriverById(driverId), findBusinessOwnerById(businessOwnerId));
            notificationService.sendNotificationToDriverApp(
                    Collections.singleton(driverId),
                    DriverAppNotificationTitle.ACQUISITION_REQUEST_SENT,
                    DriverAppNotificationBody.getAcquisitionRequestSentBody(driverAcquisition.getBusinessOwner().getFirstName()));
            driverAcquisitionRepository.save(driverAcquisition);
        }
    }

    private Driver findDriverById(Long id) {
        Optional<Driver> driver = driverRepository.findDriverById(id);
        if (driver.isPresent()) {
            return driver.get();
        }
        throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
    }

    private BusinessOwner findBusinessOwnerById(Long id) {
        Optional<BusinessOwner> businessOwner = businessOwnerRepository.findById(id);
        if (businessOwner.isPresent()) {
            return businessOwner.get();
        }
        throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
    }

    public Object assignDriverToTrip(AssignDriverDto assignDriverDto) {
        Optional<DriverAcquisition> driverAcquisition = driverAcquisitionRepository.findByBusinessOwnerAndDriver(assignDriverDto.getBusinessOwnerId(), assignDriverDto.getDriverId());
        if (driverAcquisition.isPresent()) {
            Driver driver = driverAcquisition.get().getDriver();
            driver.setDriverStatus(DriverStatusEnum.NOT_AVAILABLE);
            driverAcquisition.get().setDriver(driver);
            driverAcquisitionRepository.save(driverAcquisition.get());
            BasicTripDto basicTripDto = BasicTripDto.builder()
                    .tripId(assignDriverDto.getTripId())
                    .userId(driver.getId())
                    .build();
            businessOwnerOfferService.assignDriver(basicTripDto);
        }
        return null;

    }

    public Offer addBusinessOwnerOffer(BusinessOwnerOfferDto businessOwnerOfferDto) {
        Optional<BusinessOwner> businessOwner = businessOwnerRepository.findById(businessOwnerOfferDto.getBusinessOwnerId());
        if (businessOwner.isPresent()) {
            Trip trip = tripService.findByIdOrElseThrow(businessOwnerOfferDto.getTripId(), TwsilaErrorCodes.TRIP_NOT_FOUND);
            trip.setTripStatus(TripStatus.TRIP_IN_NEGOTIATION);
            Driver driver = findDriverById(businessOwnerOfferDto.getDriverId());
            Offer offer = Offer.builder()
                    .trip(trip)
                    .businessOwnerId(businessOwner.get().getId())
                    .driver(driver)
                    .driverOffer(businessOwnerOfferDto.getNewSuggestedOffer())
                    .acceptanceStatus(AcceptanceType.PROPOSED)
                    .creationDate(String.valueOf(System.currentTimeMillis()))
                    .build();
            offer = offerRepository.save(offer);
            trip.getOffers().add(offer);
            tripRepository.save(trip);
            return offer;
        }
        throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
    }


    public List<SelectTripResponseDto> selectTrip(SelectTripRequestDto selectTripRequestDto) {
        TripModelType tripModelType = selectTripRequestDto.getTripModelType();
        List<SelectTripResponseDto> trips = switch (tripModelType) {
            case SCHEDULED_TRIPS ->
                    tripService.findScheduledTrips().stream()
                            .map(tripMapper::fromEntityToSelectTripResponseDto)
                            .map(trip -> tripMapper.getBoRelatedTrips(trip, selectTripRequestDto.getUserId()))
                            .collect(Collectors.toList());
            case ALL_TRIPS ->
                    tripService.findAllAndNotOffered().stream()
                            .map(tripMapper::fromEntityToSelectTripResponseDto)
                            .map(trip -> tripMapper.getBoRelatedTrips(trip, selectTripRequestDto.getUserId()))
                            .collect(Collectors.toList());
            case OFFERED_TRIPS ->
                    tripRepository.findAll().stream().map(tripMapper::fromEntityToSelectTripResponseDto)
                            .map(trip -> tripMapper.getBoRelatedTrips(trip, selectTripRequestDto.getUserId()))
                            .collect(Collectors.toList());
            case TODAY_TRIPS ->
                    tripService.findTodayTrips().stream().map(tripMapper::fromEntityToSelectTripResponseDto)
                            .map(trip -> tripMapper.getBoRelatedTrips(trip, selectTripRequestDto.getUserId()))
                            .collect(Collectors.toList());
            default -> null;
        };

        assert trips != null;
        return TwsilaUtils.filterAndSortForBusinessOwner(trips, selectTripRequestDto).stream()
//                .peek(t -> t.setOffers(offerRepository.findAllOffersByTripId(t.getId())))
                .toList();
    }

    public List<SelectTripResponseDto> selectMyTrips(SelectTripRequestDto selectTripRequestDto) {
        TripModelType tripModelType = selectTripRequestDto.getTripModelType();
        List<SelectTripResponseDto> trips = switch (tripModelType) {
            case SCHEDULED_TRIPS ->
                    tripService.findAcceptedScheduledTripsBO(selectTripRequestDto.getUserId()).stream()
                            .map(tripMapper::fromEntityToSelectTripResponseDto)
                            .map(a -> tripMapper.getBoRelatedTrips(a, selectTripRequestDto.getUserId()))
                            .collect(Collectors.toList());
            case OLD_TRIPS ->
                    tripService.findOldTripsBO(selectTripRequestDto.getUserId()).stream()
                            .map(tripMapper::fromEntityToSelectTripResponseDto)
                            .map(a -> tripMapper.getBoRelatedTrips(a, selectTripRequestDto.getUserId()))
                            .collect(Collectors.toList());
            case TODAY_TRIPS ->
                    tripService.findAllAcceptedTripsTodayBO(selectTripRequestDto.getUserId()).stream()
                            .map(tripMapper::fromEntityToSelectTripResponseDto)
                            .map(a -> tripMapper.getBoRelatedTrips(a, selectTripRequestDto.getUserId()))
                            .collect(Collectors.toList());
            default -> null;
        };

        assert trips != null;
        return TwsilaUtils.filterAndSortForBusinessOwner(trips, selectTripRequestDto).stream()
//                .peek(t -> t.setOffers(offerRepository.findAllOffersByTripId(t.getId())))
                .toList();
    }

    public List<DriverAcquisition> getAcquisitionRequestsForDriver(Long driverId) {
        assert (driverId != null);
        return driverAcquisitionRepository.findPendingByDriver(driverId);
    }

    public void takeActionOnAcquisitionRequestForDriver(AcquisitionDto acquisitionDto) {
        Optional<DriverAcquisition> driverAcquisition = driverAcquisitionRepository.findById(acquisitionDto.getAcquisitionId());
        if (driverAcquisition.isPresent()) {
            if(acquisitionDto.getDriverAcquisitionDecision() == DriverAcquisitionEnum.ACCEPTED) {
                if(driverAcquisition.get().getDriver().getBusinessOwnerId() != null) {
                    throw new GeneralValidationException(TwsilaErrorCodes.INVALID_INPUT);
                }
                Long businessOwnerId = driverAcquisition.get().getBusinessOwner().getId();
                findBusinessOwnerById(businessOwnerId);
                driverAcquisition.get().getDriver().setBusinessOwnerId(businessOwnerId);
                driverRepository.save(driverAcquisition.get().getDriver());
            }
            //driverAcquisition.get().setDriverAcquisitionEnum(acquisitionDto.getDriverAcquisitionDecision());
            driverAcquisitionRepository.delete(driverAcquisition.get());
            return;
        }
        throw new GeneralValidationException(TwsilaErrorCodes.RECORD_NOT_FOUND);
    }

    public List<Driver> findPendingDriversByBusinessOwner(Long businessOwnerId) {
        return driverAcquisitionRepository.findPendingDriversByBusinessOwner(businessOwnerId);
    }
}

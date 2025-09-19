package com.twsila.trip.service;

import com.twsila.common.constant.TwsilaConstants;
import com.twsila.common.dto.FullTripDto;
import com.twsila.common.entity.related_entity.TripImage;
import com.twsila.common.entity.trip.*;
import com.twsila.common.enums.ServiceType;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralFileException;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.persistence.repository.TripRepository;
import com.twsila.persistence.repository.lookup.*;
import com.twsila.persistence.service.FileService;
import jakarta.transaction.Transactional;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.twsila.common.constant.TwsilaConstants.SLASH;

@Service
@Transactional
@RequiredArgsConstructor
public class TripService {
    private final TripRepository tripRepository;
    private final FileService fileService;
    private final MaterialTypeRepository materialTypeRepository;
    private final PackingTypeRepository packingTypeRepository;
    private final TankSizeRepository tankSizeRepository;
    private final FrozenTypeRepository frozenTypeRepository;
    private final ShippingTypeRepository shippingTypeRepository;
    private final TankTypeRepository tankTypeRepository;

    public Trip insertTrip(FullTripDto fullTripDto) throws IOException {
        Optional<Trip> draftedTrip = tripRepository.findDraftedTrip(fullTripDto.getPassenger().getPassengerId());
        Trip trip = toEntity(fullTripDto);
        draftedTrip.ifPresent(tripRepository::delete);
        saveTripDetails(trip, fullTripDto);
        long tripId = tripRepository.save(trip).getId();
        setTripImages(trip, fullTripDto, TwsilaUtils.TRIP_PREFIX + tripId);
        fileService.uploadFiles(fullTripDto.getTripImages(), TwsilaUtils.TRIP_PREFIX + tripId);
        trip.setTripNumber(generateTripNumber(String.valueOf(tripId), trip.getServiceType()));
        return tripRepository.save(trip);
    }

    private Trip toEntity(FullTripDto fullTripDto) throws IOException {
        return switch (fullTripDto.getServiceType()) {
            case GOODS -> new GoodsTrip(fullTripDto);
            case CAR_AID -> new CarAidTrip(fullTripDto);
            case FROZEN -> new FrozenTrip(fullTripDto);
            case FURNITURE -> new FurnitureTrip(fullTripDto);
            case PERSONS -> new PersonTrip(fullTripDto);
            case DRINK_WATER_TANK -> new DrinkWaterTankTrip(fullTripDto);
            case OTHER_TANK -> new OtherTankTrip(fullTripDto);
        };
    }

    private void saveTripDetails(Trip trip, FullTripDto fullTripDto) {
        switch (fullTripDto.getServiceType()) {
            case GOODS -> {
                ((GoodsTrip) trip).setMaterialType(fullTripDto.getMaterialType() != null ? materialTypeRepository.findById(fullTripDto.getMaterialType()).orElse(null) : null);
                ((GoodsTrip) trip).setPackingType(fullTripDto.getPackingType() != null ? packingTypeRepository.findById(fullTripDto.getPackingType()).orElse(null) : null);
            }
            case FROZEN -> {
                ((FrozenTrip) trip).setFrozenType(fullTripDto.getFrozenType() != null ? frozenTypeRepository.findById(fullTripDto.getFrozenType()).orElse(null) : null);
                ((FrozenTrip) trip).setShippingType(fullTripDto.getShippingType() != null ? shippingTypeRepository.findById(fullTripDto.getShippingType()).orElse(null) : null);
            }
            case DRINK_WATER_TANK -> {
                ((DrinkWaterTankTrip) trip).setTankSize(fullTripDto.getTankSize() != null ? tankSizeRepository.findById(fullTripDto.getTankSize()).orElse(null) : null);
            }
            case OTHER_TANK -> {
                ((OtherTankTrip) trip).setTankType(fullTripDto.getTankType() != null ? tankTypeRepository.findById(fullTripDto.getTankType()).orElse(null) : null);
            }
            default -> {
            }
        }
    }

    public void setTripImages(Trip trip, FullTripDto fullTripDto, String fullUserId) {
        if (fullTripDto.getTripImages() != null && fullTripDto.getTripImages().get(0).getSize() != 0) {
            long totalImagesSize = 0L;
            List<TripImage> images = new ArrayList<>();
            for (MultipartFile multipartFile : fullTripDto.getTripImages()) {
                TripImage tripImage = new TripImage();
                tripImage.setImageName(multipartFile.getOriginalFilename());
                tripImage.setUrl(fileService.generateFileUrl(fullUserId, multipartFile.getOriginalFilename()));
                tripImage.setTrip(trip);
                totalImagesSize += multipartFile.getSize();
                images.add(tripImage);
            }
            if (totalImagesSize > TwsilaConstants.MEGA_BYTE * TwsilaConstants.NUMBER_OF_MEGA_BYTES) {
                throw new GeneralFileException(TwsilaErrorCodes.FILE_SIZE_EXCEEDED);
            }
            trip.setTripImages(images);
        }
    }

    private String generateTripNumber(@NonNull String tripId,@NonNull ServiceType serviceType) {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyyHHmm");
        String formattedDateTime = currentDateTime.format(formatter);
        StringBuilder tripIdBuilder = new StringBuilder(formattedDateTime).append('-').append(
                IntStream.range(0, (int) TwsilaConstants.TRIP_NUMBER_DIGITS_COUNT - tripId.length())
                        .mapToObj(i -> "0")
                        .collect(Collectors.joining()))
                .append(tripId);
        return switch (serviceType) {
            case GOODS -> TwsilaConstants.GOODS_TRIP_PREFIX + tripIdBuilder;
            case FROZEN -> TwsilaConstants.FROZEN_TRIP_PREFIX + tripIdBuilder;
            case FURNITURE -> TwsilaConstants.FURNITURE_TRIP_PREFIX + tripIdBuilder;
            case PERSONS -> TwsilaConstants.PERSONS_TRIP_PREFIX + tripIdBuilder;
            case OTHER_TANK -> TwsilaConstants.OTHER_TANK_TRIP_PREFIX + tripIdBuilder;
            case CAR_AID -> TwsilaConstants.CAR_AID_TRIP_PREFIX + tripIdBuilder;
            case DRINK_WATER_TANK -> TwsilaConstants.DRINK_WATER_TRIP_PREFIX + tripIdBuilder;
        };
    }

    public List<Trip> getTripByPassengerId(Long passengerId) {
        return tripRepository.findByPassengerId(passengerId);
    }

    public Trip findByIdOrElseThrow(long id, String errorCode) {
        Optional<Trip> trip = tripRepository.findById(id);
        if (trip.isPresent())
            return trip.get();
        throw new GeneralValidationException(errorCode);
    }

    public List<Trip> findAllAndNotOffered() {
        return tripRepository.findAllWaitingForPaymentTripsORNotDraftTripsAndNotOffered();
    }

    public List<Trip> findScheduledTrips() {
        return tripRepository.findByDateIsNotNullOrderByCreationDateDesc();
    }

    public List<Trip> findAcceptedScheduledTrips(Long driverId) {
        return tripRepository.findAcceptedScheduledTrips(driverId);
    }

    public List<Trip> findAcceptedScheduledTripsBO(Long businessOwner) {
        return tripRepository.findAcceptedScheduledTripsByBO(businessOwner);
    }

    public List<Trip> findAllAcceptedTripsToday(Long driverId) {
        return tripRepository.findAllAcceptedTripsToday(driverId);
    }

    public List<Trip> findAllAcceptedTripsTodayBO(Long businessOwner) {
        return tripRepository.findAllAcceptedTripsTodayBO(businessOwner);
    }

    public List<Trip> findOldTrips(Long driverId) {
        return tripRepository.findOldTrips(driverId);
    }

    public List<Trip> findOldTripsBO(Long businessOwnerId) {
        return tripRepository.findOldTripsBO(businessOwnerId);
    }

    public List<Trip> findTodayTrips() {
        return tripRepository.findAllTripsToday();
    }
}

package com.twsila.trip.mapper;

import com.twsila.common.dto.*;

import com.twsila.common.entity.related_entity.TripImage;
import com.twsila.common.entity.trip.*;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
@Slf4j
public class TripMapper {
    private final OfferMapper offerMapper;
    private final TripPassengerMapper passengerMapper;

    public SelectTripResponseDto fromEntityToSelectTripResponseDto(Trip originalTrip) {
        log.info("in TripMapper: fromEntityToSelectTripResponseDto");
        if (originalTrip instanceof FrozenTrip) {
            return fromFrozenTripToSelectTripDto((FrozenTrip) originalTrip);
        } else if (originalTrip instanceof GoodsTrip) {
            return fromGoodsTripToSelectTripDto((GoodsTrip) originalTrip);
        } else if (originalTrip instanceof FurnitureTrip) {
            return fromFurnitureTripToSelectTripDto((FurnitureTrip) originalTrip);
        } else if (originalTrip instanceof OtherTankTrip) {
            return fromOtherTankTripToSelectTripDto((OtherTankTrip) originalTrip);
        } else if (originalTrip instanceof PersonTrip) {
            return fromPersonTripToSelectTripDto((PersonTrip) originalTrip);
        } else if (originalTrip instanceof CarAidTrip) {
            return fromCarAidTripToSelectTripDto((CarAidTrip) originalTrip);
        } else if (originalTrip instanceof DrinkWaterTankTrip) {
            return fromDrinkWaterTankTripToSelectTripDto((DrinkWaterTankTrip) originalTrip);
        }
        throw new GeneralValidationException("Invalid trip type!");
    }

    public void copySharedAttributes(Trip originalTrip, SelectTripResponseDto tripDto) {
        tripDto.setId(originalTrip.getId());
        tripDto.setPickupLocation(originalTrip.getPickupLocation());
        tripDto.setDestination(originalTrip.getDestination());
        tripDto.setTripStatus(originalTrip.getTripStatus().toString());
        tripDto.setLaunchDate(originalTrip.getLaunchDateTimestamp());
        tripDto.setPassenger(passengerMapper.fromEntityToSelectTripPassengerDto(originalTrip.getPassenger()));
        tripDto.setNotes(originalTrip.getNotes());
        tripDto.setClientOffer(originalTrip.getClientOffer() != null ? originalTrip.getClientOffer() : 0);
        tripDto.setPassengerRating(originalTrip.getPassengerRating() != null ? originalTrip.getPassengerRating() : -1.0);
        tripDto.setDriverRating(originalTrip.getDriverRating() != null ? originalTrip.getDriverRating() : -1.0);
        tripDto.setTripRating(originalTrip.getTripRating() != null ? originalTrip.getTripRating() : -1.0);
        tripDto.setCreationDate(String.valueOf(System.currentTimeMillis()));
        tripDto.setOffers(
                originalTrip.getOffers().stream().map(
                        offerMapper::fromEntityToSelectTripOfferDto).toList());
        tripDto.setCancelledByEnum(originalTrip.getCancelledByEnum());
        tripDto.setTripImages(originalTrip.getTripImages().stream().map(TripImage::getUrl).toList());
        tripDto.setCompletionDate(originalTrip.getCompletionDate());
        tripDto.setTripNumber(originalTrip.getTripNumber());
    }

    public SelectTripResponseDto fromGoodsTripToSelectTripDto(GoodsTrip originalTrip) {
        SelectTripResponseDto tripDto = new SelectTripResponseDto();
        copySharedAttributes(originalTrip, tripDto);
        tripDto.setContainsLift(originalTrip.isContainsLift());
        tripDto.setContainsLoading(originalTrip.isContainsLoading());
        tripDto.setContainsPacking(originalTrip.isContainsPacking());
        tripDto.setPayloadWeight(originalTrip.getPayloadWeight());
        tripDto.setServiceType(originalTrip.getServiceType().toString());
        tripDto.setMaterialType(originalTrip.getMaterialType());
        tripDto.setPackingType(originalTrip.getPackingType());
        return tripDto;
    }

    public SelectTripResponseDto fromFrozenTripToSelectTripDto(FrozenTrip originalTrip) {
        SelectTripResponseDto tripCopy = new SelectTripResponseDto();
        copySharedAttributes(originalTrip, tripCopy);
        tripCopy.setContainsLift(originalTrip.isContainsLift());
        tripCopy.setContainsLoading(originalTrip.isContainsLoading());
        tripCopy.setContainsPacking(originalTrip.isContainsPacking());
        tripCopy.setPayloadWeight(originalTrip.getPayloadWeight());
        tripCopy.setServiceType(originalTrip.getServiceType().toString());
        tripCopy.setShippingType(originalTrip.getShippingType());
        tripCopy.setFrozenType(originalTrip.getFrozenType());
        return tripCopy;
    }

    public SelectTripResponseDto fromCarAidTripToSelectTripDto(CarAidTrip originalTrip) {
        SelectTripResponseDto tripCopy = new SelectTripResponseDto();
        copySharedAttributes(originalTrip, tripCopy);
        tripCopy.setServiceType(originalTrip.getServiceType().toString());
        return tripCopy;
    }

    public SelectTripResponseDto fromDrinkWaterTankTripToSelectTripDto(DrinkWaterTankTrip originalTrip) {
        SelectTripResponseDto tripCopy = new SelectTripResponseDto();
        copySharedAttributes(originalTrip, tripCopy);
        tripCopy.setServiceType(originalTrip.getServiceType().toString());
        tripCopy.setTankSize(TankSizeDto.builder()
                .id(originalTrip.getTankSize().getId())
                .value(originalTrip.getTankSize().getValue())
                .valueAr(originalTrip.getTankSize().getValueAr())
                .build());
        return tripCopy;
    }

    public SelectTripResponseDto fromFurnitureTripToSelectTripDto(FurnitureTrip originalTrip) {
        SelectTripResponseDto tripCopy = new SelectTripResponseDto();
        copySharedAttributes(originalTrip, tripCopy);
        tripCopy.setContainsLift(originalTrip.isContainsLift());
        tripCopy.setContainsLoading(originalTrip.isContainsLoading());
        tripCopy.setContainsPacking(originalTrip.isContainsPacking());
        tripCopy.setServiceType(originalTrip.getServiceType().toString());
        tripCopy.setContainsAssemble(originalTrip.isContainsAssemble());
        tripCopy.setFurnitureItems(originalTrip.getFurnitureItems());
        return tripCopy;
    }

    public SelectTripResponseDto fromOtherTankTripToSelectTripDto(OtherTankTrip originalTrip) {
        SelectTripResponseDto tripCopy = new SelectTripResponseDto();
        copySharedAttributes(originalTrip, tripCopy);
        tripCopy.setServiceType(originalTrip.getServiceType().toString());
        tripCopy.setTankType(TankTypeDto.builder()
                .id(originalTrip.getTankType().getId())
                .value(originalTrip.getTankType().getValue())
                .valueAr(originalTrip.getTankType().getValueAr())
                .build());
        return tripCopy;
    }

    public SelectTripResponseDto fromPersonTripToSelectTripDto(PersonTrip originalTrip) {
        SelectTripResponseDto tripCopy = new SelectTripResponseDto();
        copySharedAttributes(originalTrip, tripCopy);
        tripCopy.setServiceType(originalTrip.getServiceType().toString());
        tripCopy.setNumberOfPassengers(NumberOfPassengerDto.builder()
                .id(originalTrip.getNumberOfPassengers().getId())
                .numberOfPassengers(originalTrip.getNumberOfPassengers().getNumberOfPassengers())
                .build());
        tripCopy.setWoman(originalTrip.isWoman());
        tripCopy.setVehicleType(VehicleTypeDto.builder()
                .id(originalTrip.getVehicleType().getId())
                .vehicleType(originalTrip.getVehicleType().getVehicleType())
                .vehicleTypeAr(originalTrip.getVehicleType().getVehicleTypeAr())
                .build());
        return tripCopy;
    }

    public SelectTripResponseDto getDriverRelatedTrips(SelectTripResponseDto trip, Long driverId) {
        List<SelectTripOfferDto> offers = trip.getOffers().stream().filter(
                offer -> offer.getDriverId().equals(driverId)).toList();
        trip.setOffers(offers);
        return trip;
    }

    public SelectTripResponseDto getBoRelatedTrips(SelectTripResponseDto trip, Long businessOwnerId) {
        List<SelectTripOfferDto> offers = trip.getOffers().stream().filter(
                offer -> Objects.nonNull(offer.getBusinessOwnerId()) && offer.getBusinessOwnerId().equals(businessOwnerId)).toList();
        trip.setOffers(offers);
        return trip;
    }
}

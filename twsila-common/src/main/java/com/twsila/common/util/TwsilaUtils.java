package com.twsila.common.util;

import com.twsila.common.dto.*;
import com.twsila.common.entity.Driver;
import com.twsila.common.enums.ServiceType;
import com.twsila.common.enums.SortCriterion;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.model.DateFilter;
import com.twsila.common.model.LocationFilter;
import com.twsila.common.model.Location;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.time.Instant;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Slf4j
public class TwsilaUtils {
    public static final long PENDING_REGISTRATION_STATUS = 1L;
    public static final long APPROVED_REGISTRATION_STATUS = 2L;
    public static final long REJECTED_REGISTRATION_STATUS = 3L;
    public static final String DRIVER_FIREBASE_APP_NAME = "driverApp";
    public static final String PASSENGER_FIREBASE_APP_NAME = "passengerApp";
    public static final Integer DAYS_TO_TRIM_BLACKLIST_TABLE = 30;
    public static final String DRIVER_PREFIX = "D-";
    public static final String TRIP_PREFIX = "T-";
    public static final String BO_PREFIX = "B-";

    private static void validateName(String name) {
        Pattern regex = Pattern.compile("[^A-Za-z\\u0600-\\u06FF\\s-]\n");
        Matcher matcher = regex.matcher(name);
        if (matcher.find()) {
            throw new GeneralValidationException(TwsilaErrorCodes.NAME_NOT_VALID);
        }
    }

    private static void validateEmail(String email) {
        Pattern regex = Pattern.compile("^(.+)@(\\S+) $.");
        Matcher matcher = regex.matcher(email);
        if (matcher.find()) {
            throw new GeneralValidationException(TwsilaErrorCodes.EMAIL_NOT_VALID);
        }
    }

    public static void validateCommons(String firstName, String lastName, String email) {
        validateName(firstName);
        validateName(lastName);
        validateEmail(email);
    }

    public static Double calculateDistance(Location pickup, Location destination) {
        return Math.sqrt(
                Math.pow(pickup.getLatitude() - destination.getLatitude(), 2)
                        + Math.pow(pickup.getLongitude() - destination.getLongitude(), 2));
    }

    public static boolean isDateWithinRange(String dateToCheck, String start, String end) {
        if (StringUtils.isEmpty(dateToCheck)) {
            return false;
        }

        try {
            Instant date = Instant.ofEpochMilli(Long.parseLong(dateToCheck));

            if (!StringUtils.isEmpty(start) && StringUtils.isEmpty(end)) {
                Instant startDate = Instant.ofEpochMilli(Long.parseLong(start));
                return !date.isBefore(startDate);
            } else if (StringUtils.isEmpty(start) && !StringUtils.isEmpty(end)) {
                Instant endDate = Instant.ofEpochMilli(Long.parseLong(end));
                return !date.isAfter(endDate);
            }

            if (!StringUtils.isEmpty(start) && !StringUtils.isEmpty(end)) {
                Instant startDate = Instant.ofEpochMilli(Long.parseLong(start));
                Instant endDate = Instant.ofEpochMilli(Long.parseLong(end));
                return !date.isBefore(startDate) && !date.isAfter(endDate);
            }

        } catch (NumberFormatException e) {
            System.err.println("Invalid timestamp format: " + e.getMessage());
            return false;
        }

        return false;
    }

    public static List<SelectTripResponseDto> filterAndSortForDriver(List<SelectTripResponseDto> trips, SelectTripRequestDto selectTripRequestDTO, Driver driver) {
        log.info("Trips before filtering: " + trips.stream().map(SelectTripResponseDto::getId).toList());
        log.info("SelectTripDto info: " + selectTripRequestDTO);
        log.info("DriverId: " + driver.getId());

        DateFilter dateFilter = selectTripRequestDTO.getDateFilter();
        LocationFilter locationFilter = selectTripRequestDTO.getLocationFilter();
        SortCriterion sortCriterion = selectTripRequestDTO.getSortCriterion();
        String serviceTypesSelected = selectTripRequestDTO.getServiceTypesSelectedByDriver();
        List<ServiceType> serviceTypes;
        if (!StringUtils.isEmpty(serviceTypesSelected)) {
            serviceTypes = serviceTypeConverter(serviceTypesSelected);
            serviceTypes.forEach(serviceType -> {
                if (!driver.getServiceTypes().contains(serviceType)) {
                    throw new GeneralValidationException(TwsilaErrorCodes.INVALID_INPUT + ": " + serviceType);
                }
            });
        } else serviceTypes = driver.getServiceTypes();

        List<SelectTripResponseDto> filteredTrips = trips.stream().filter(t -> isTripTypeMatchesDriverType(t, serviceTypes))
                .filter(t -> isDriverEligibleForTrip(t, driver))
                .filter(t -> isTripInDateRange(t, dateFilter))
                .filter(t -> isTripInLocation(t, locationFilter)).toList();

        log.info("Trips After filtering: " + filteredTrips.stream().map(SelectTripResponseDto::getId).toList());
        return sortByCriterion(filteredTrips, selectTripRequestDTO, sortCriterion);
    }

    public static List<SelectTripResponseDto> filterAndSortForBusinessOwner(List<SelectTripResponseDto> trips, SelectTripRequestDto selectTripRequestDTO) {
        log.info("Trips before filtering: " + trips.stream().map(SelectTripResponseDto::getId).toList());
        log.info("SelectTripDto info: " + selectTripRequestDTO);
        //log.info("DriverId: " + driver.getId());
        DateFilter dateFilter = selectTripRequestDTO.getDateFilter();
        LocationFilter locationFilter = selectTripRequestDTO.getLocationFilter();
        SortCriterion sortCriterion = selectTripRequestDTO.getSortCriterion();
        List<ServiceType> serviceTypes = serviceTypeConverter(selectTripRequestDTO.getServiceTypesSelectedByBusinessOwner());

        List<SelectTripResponseDto> filteredTrips = trips.stream().filter(t -> isTripTypeSelectedByBusinessOwner(t, serviceTypes))
                .filter(t -> isTripInDateRange(t, dateFilter))
                .filter(t -> isTripInLocation(t, locationFilter)).toList();
        log.info("Trips After filtering: " + filteredTrips.stream().map(SelectTripResponseDto::getId).toList());
        return sortByCriterion(filteredTrips, selectTripRequestDTO, sortCriterion);
    }

    private static List<SelectTripResponseDto> sortByCriterion(List<SelectTripResponseDto> trips, SelectTripRequestDto selectTripRequestDTO, SortCriterion sortCriterion) {
        List<SelectTripResponseDto> auxList = new ArrayList<>(trips);
        if (sortCriterion != null) {
            switch (sortCriterion) {
                case HIGH_PRICE -> auxList.sort(Comparator.comparingDouble(SelectTripResponseDto::getClientOffer).reversed());
                case NEAREST_TO_ME ->
                        auxList.sort(Comparator.comparingDouble(trip -> calculateDistance(trip.getPickupLocation(), selectTripRequestDTO.getCurrentLocation())));
                case LIGHT_WEIGHT -> sortByLightWeight(auxList);
                case REQUEST_DATE -> auxList.sort(Comparator.comparing(SelectTripResponseDto::getCreationDate).reversed());
                case SHORT_DISTANCE ->
                        auxList.sort(Comparator.comparingDouble(trip -> calculateDistance(trip.getPickupLocation(), trip.getDestination())));
                case TOP_RATED_CLIENT -> auxList.sort(Comparator.comparingDouble(SelectTripResponseDto::getPassengerRating).reversed());
            }
        }
        return auxList;
    }

    private static void sortByLightWeight(List<SelectTripResponseDto> trips) {
        trips.stream()
                .filter(trip -> trip.getServiceType().equals(ServiceType.GOODS.toString()) ||
                        trip.getServiceType().equals(ServiceType.FROZEN.toString()))
                .sorted(Comparator.comparingDouble(SelectTripResponseDto::getPayloadWeight));
    }

    public static List<ServiceType> serviceTypeConverter(String serviceTypes) {
        return Arrays.stream(serviceTypes.split(","))
                .map(String::trim)
                .map(ServiceType::valueOf)
                .collect(Collectors.toList());
    }

    private static boolean isTripInLocation(SelectTripResponseDto trip, LocationFilter locationFilter) {
        if (locationFilter == null) {
            return true;
        }

        boolean isPickupLocationMatch = Optional.ofNullable(locationFilter.getPickup())
                .map(filterPickup -> Optional.ofNullable(trip.getPickupLocation())
                        .map(Location::getCityName)
                        .map(cityName -> cityName.equals(filterPickup.getCityName()))
                        .orElse(false))
                .orElse(true);

        boolean isDestinationMatch = Optional.ofNullable(locationFilter.getDestination())
                .map(filterDestination -> Optional.ofNullable(trip.getDestination())
                        .map(Location::getCityName)
                        .map(cityName -> cityName.equals(filterDestination.getCityName()))
                        .orElse(false))
                .orElse(true);

        return isPickupLocationMatch && isDestinationMatch;
    }

    private static boolean isTripInDateRange(SelectTripResponseDto trip, DateFilter dateFilter) {
        return dateFilter == null || isDateWithinRange(trip.getLaunchDateTimestamp(), dateFilter.getStartDate(), dateFilter.getEndDate());
    }

    private static boolean isTripTypeSelectedByBusinessOwner(SelectTripResponseDto trip, List<ServiceType> serviceTypes) {
        return serviceTypes.contains(ServiceType.valueOf(trip.getServiceType()));
    }

    private static boolean isTripTypeMatchesDriverType(SelectTripResponseDto trip, List<ServiceType> serviceTypes) {
        boolean isMatches = serviceTypes.contains(ServiceType.valueOf(trip.getServiceType()));
        log.info(isMatches + " in isTripTypeMatchesDriverType | tripId: " + trip.getId() + " serviceTypes:" + serviceTypes);
        return isMatches;
    }

    private static boolean isDriverEligibleForTrip(SelectTripResponseDto trip, Driver driver) {
        log.info("in isDriverEligibleForTrip | tripId: " + trip.getId() + " DriverId: " + driver.getId());
        if (trip.getServiceType().equals(ServiceType.FROZEN.toString())) {
            return isFrozenTripMatchesDriverCriteria(trip, driver);
        } else if (trip.getServiceType().equals(ServiceType.GOODS.toString())) {
            return isGoodsTripMatchesDriverCriteria(trip, driver);
        } else if (trip.getServiceType().equals(ServiceType.FURNITURE.toString())) {
            return isFurnitureTripMatchesDriverCriteria(trip, driver);
        } else if (trip.getServiceType().equals(ServiceType.OTHER_TANK.toString())) {
            return isOtherTankTripMatchesDriverCriteria(trip, driver);
        } else if (trip.getServiceType().equals(ServiceType.PERSONS.toString())) {
            return isPersonTripMatchesDriverCriteria(trip, driver);
        } else if (trip != null) {
            return true;
        }
        throw new GeneralValidationException("Invalid trip type!");
    }

    private static boolean isPersonTripMatchesDriverCriteria(SelectTripResponseDto personTrip, Driver driver) {
        boolean isMatches = driver.getServiceTypes().contains(ServiceType.PERSONS) &&
                personTrip.getNumberOfPassengers() != null &&
                driver.getNumberOfPassengers() != null &&
                personTrip.getNumberOfPassengers().getNumberOfPassengers() <= driver.getNumberOfPassengers().getNumberOfPassengers() &&
                personTrip.getPassenger().getCountryCode() != null &&
                personTrip.getPassenger().getCountryCode() == driver.getCountryCode() &&
                personTrip.getVehicleType() != null && driver.getVehicleType() != null && Objects.equals(driver.getVehicleType().getId(), personTrip.getVehicleType().getId());
        log.info(isMatches + " in isPersonTripMatchesDriverCriteria | tripId: " + personTrip.getId() + " DriverId: " + driver.getId());
        return isMatches;
    }

    private static boolean isFrozenTripMatchesDriverCriteria(SelectTripResponseDto frozenTrip, Driver driver) {
        boolean isMatches = driver.getServiceTypes().contains(ServiceType.FROZEN) &&
                (!frozenTrip.isContainsPacking() || driver.isHasPacking()) &&
                (!frozenTrip.isContainsLift() || driver.isHasLifting()) &&
                (!frozenTrip.isContainsLoading() || driver.isHasLoading()) &&
                frozenTrip.getPassenger().getCountryCode() != null &&
                frozenTrip.getPassenger().getCountryCode() == driver.getCountryCode();
        log.info(isMatches + " in isFrozenTripMatchesDriverCriteria | tripId: " + frozenTrip.getId() + " DriverId: " + driver.getId());
        return isMatches;
    }

    private static boolean isGoodsTripMatchesDriverCriteria(SelectTripResponseDto goodsTrip, Driver driver) {
        boolean isMatches = driver.getServiceTypes().contains(ServiceType.GOODS) &&
                (!goodsTrip.isContainsPacking() || driver.isHasPacking()) &&
                (!goodsTrip.isContainsLift() || driver.isHasLifting()) &&
                (!goodsTrip.isContainsLoading() || driver.isHasLoading()) &&
                goodsTrip.getPassenger().getCountryCode() != null &&
                goodsTrip.getPassenger().getCountryCode() == driver.getCountryCode();
        log.info(isMatches + " in isGoodsTripMatchesDriverCriteria | tripId: " + goodsTrip.getId() + " DriverId: " + driver.getId());
        return isMatches;
    }

    private static boolean isFurnitureTripMatchesDriverCriteria(SelectTripResponseDto furnitureTrip, Driver driver) {
        boolean isMatches = driver.getServiceTypes().contains(ServiceType.FURNITURE) &&
                (!furnitureTrip.isContainsPacking() || driver.isHasPacking()) &&
                (!furnitureTrip.isContainsLift() || driver.isHasLifting()) &&
                (!furnitureTrip.isContainsLoading() || driver.isHasLoading()) &&
                furnitureTrip.getPassenger().getCountryCode() != null &&
                furnitureTrip.getPassenger().getCountryCode() == driver.getCountryCode();
        log.info(isMatches + " in isFurnitureTripMatchesDriverCriteria | tripId: " + furnitureTrip.getId() + " DriverId: " + driver.getId());
        return isMatches;
    }

    private static boolean isOtherTankTripMatchesDriverCriteria(SelectTripResponseDto otherTankTrip, Driver driver) {
        boolean isMatches = driver.getServiceTypes().contains(ServiceType.OTHER_TANK) &&
                driver.getTankType() != null && Objects.equals(otherTankTrip.getTankType().getId(), driver.getTankType().getId()) &&
                otherTankTrip.getPassenger().getCountryCode() != null &&
                otherTankTrip.getPassenger().getCountryCode() == driver.getCountryCode();
        log.info(isMatches + " in isOtherTankTripMatchesDriverCriteria | tripId: " + otherTankTrip.getId() + " DriverId: " + driver.getId());
        return isMatches;
    }

    public static boolean isValidTimestamp(String timestamp) {
        String regex = "\\d{13}";
        try {
            long parsedTimestamp = Long.parseLong(timestamp);
            return parsedTimestamp > 0 && Pattern.matches(regex, timestamp);
        }catch (Exception e) {
            return false;
        }
    }
}

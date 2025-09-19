package com.twsila.security.authentication.service;

import com.twsila.security.authentication.model.BusinessOwnerUserDetails;
import com.twsila.security.authentication.model.DriverUserDetails;
import com.twsila.security.authentication.model.PassengerUserDetails;
import com.twsila.common.enums.UserType;
import com.twsila.common.entity.BusinessOwner;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.Passenger;
import com.twsila.persistence.repository.BusinessOwnerRepository;
import com.twsila.persistence.repository.DriverRepository;
import com.twsila.persistence.repository.PassengerRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Log4j2
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final DriverRepository driverRepository;
    private final PassengerRepository passengerRepository;
    private final BusinessOwnerRepository businessOwnerRepository;
    private final HttpServletRequest request;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserType userType = null;
        try {
            userType = UserType.valueOf(request.getHeader("User-Type"));
        }catch (Exception exception) {
            log.error("User-Type is not correctly injected in header");
        }
        if (userType == UserType.DRIVER) {
            Driver driver = driverRepository.findByMobile(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Driver not found with mobile: " + username));
            return new DriverUserDetails(driver);
        } else if (userType == UserType.PASSENGER) {
            Passenger passenger = passengerRepository.findByMobile(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Passenger not found with mobile: " + username));
            return new PassengerUserDetails(passenger);
        } else if (userType == UserType.BUSINESS_OWNER) {
            BusinessOwner businessOwner = businessOwnerRepository.findByMobile(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Business Owner not found with mobile: " + username));
            return new BusinessOwnerUserDetails(businessOwner);
        }
        return null;
    }
}

package com.twsila.passenger.service;

import com.twsila.common.dto.PassengerDto;
import com.twsila.common.entity.Passenger;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.persistence.repository.PassengerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class PassengerService {
    private final PassengerRepository passengerRepository;

    public Passenger passengerRegistration(PassengerDto passengerDto){
        String firstName = passengerDto.getFirstName();
        String lastName = passengerDto.getLastName();
        String email = passengerDto.getEmail();
        TwsilaUtils.validateCommons(firstName,lastName,email);
        String mobileNumber = passengerDto.getMobile();
        Optional<Passenger> passengerCheck = passengerRepository.findByMobile(mobileNumber);
        if(passengerCheck.isPresent()){
            throw new GeneralUserException(TwsilaErrorCodes.USER_ALREADY_EXIST);
        }
       return passengerRepository.save(passengerDto.toEntity());
    }
    public Passenger passengerUpdateProfile(PassengerDto passengerDto){
        Optional<Passenger> passengerCheck = passengerRepository.findById(passengerDto.getPassengerId());
        if(passengerCheck.isEmpty()){
            throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
        }
        String firstName = passengerDto.getFirstName();
        String lastName = passengerDto.getLastName();
        String email = passengerDto.getEmail();
        TwsilaUtils.validateCommons(firstName,lastName,email);
        return passengerRepository.save(passengerDto.fromDtoToEntityUpdate(passengerCheck.get()));
    }
}

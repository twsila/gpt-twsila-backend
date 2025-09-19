package com.twsila.common.exception_handler.repository;

import com.twsila.common.exception_handler.ResponseType;
import com.twsila.common.exception_handler.entity.messages.GeneralResponseDetails;
import com.twsila.common.exception_handler.entity.messages.GeneralResponseDetailsPK;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface GeneralResponseRepository extends JpaRepository<GeneralResponseDetails, GeneralResponseDetailsPK> {
    List<GeneralResponseDetails> findByIdResponseType(ResponseType responseType);
}

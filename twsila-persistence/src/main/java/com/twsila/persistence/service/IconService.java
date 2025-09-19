package com.twsila.persistence.service;

import com.twsila.common.entity.related_entity.Icon;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.persistence.repository.IconRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class IconService {
    private final IconRepository iconRepository;

    public Icon findById(Long id) {
        Optional<Icon> icon = iconRepository.findById(id);
        if(icon.isPresent())
            return icon.get();
        throw new GeneralValidationException(TwsilaErrorCodes.RECORD_NOT_FOUND);
    }

}

package com.twsila.security.authentication.service;

import com.twsila.security.authentication.entity.TokenDetails;
import com.twsila.security.authentication.repository.TokenDetailsRepository;
import com.twsila.common.enums.UserType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TokenDetailsService {
    private final TokenDetailsRepository tokenDetailsRepository;

    public TokenDetails findById(Long id) {
        return tokenDetailsRepository.findById(id).orElse(null);
    }

    public Optional<TokenDetails> findByRefreshToken(String refreshToken) {
        return tokenDetailsRepository.findByRefreshToken(refreshToken);
    }

    public TokenDetails cleanAndSave(TokenDetails tokenDetails) {
        tokenDetailsRepository.deleteByUserIdAndUserType(tokenDetails.getUserId(), tokenDetails.getUserType());
        return tokenDetailsRepository.save(tokenDetails);
    }

    public void deleteById(Long id) {
        tokenDetailsRepository.deleteById(id);
    }

    public Set<TokenDetails> findByUserIdAndUserType(Long userId, UserType userType) {
        return tokenDetailsRepository.findByUserIdAndUserType(userId, userType);
    }
}

package com.twsila.security.authentication.service;

import com.twsila.common.util.TwsilaUtils;
import com.twsila.security.authentication.entity.TokenBlacklist;
import com.twsila.security.authentication.repository.TokenBlacklistRepository;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Getter
public class TokenBlacklistService {
    private final TokenBlacklistRepository tokenBlacklistRepository;
    private Set<String> tokenBlacklist;

    @PostConstruct
    public void cacheBlacklist() {
        tokenBlacklist = tokenBlacklistRepository.findAll()
                .stream().map(TokenBlacklist::getToken)
                .collect(Collectors.toSet());
    }

    public void addTokenToBlacklist(String token) {
        TokenBlacklist t = TokenBlacklist.builder()
                .token(token)
                .creationDate(String.valueOf(System.currentTimeMillis()))
                .build();
        tokenBlacklistRepository.save(t);
        tokenBlacklist.add(token);
    }

    @Scheduled(cron = "0 0 3 7 * ?")
    public void trimBlacklistTable() {
        LocalDate today = LocalDate.now();
        LocalDate dateXDaysAgo = today.minusDays(TwsilaUtils.DAYS_TO_TRIM_BLACKLIST_TABLE);
        ZonedDateTime zonedDateTime = dateXDaysAgo.atStartOfDay(ZoneId.systemDefault());
        long timestamp = zonedDateTime.toInstant().toEpochMilli();
        tokenBlacklistRepository.deleteOldToken(String.valueOf(timestamp));
    }
}

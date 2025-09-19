//package com.twsila.common.service;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class RedisUserService {
//    private final RedisTemplate<String, Object> redisTemplate;
//    @Value("${jwt.access-token.expiration}")
//    private Long RECORD_FLUSH_TIME;
//
//    private static final String TOKENS_KEY = "auth:token-blacklist";
//
//    public void addTokenToBlacklist(String token) {
//        long score = System.currentTimeMillis() / 1000L + RECORD_FLUSH_TIME;
//        redisTemplate.opsForZSet().add(TOKENS_KEY, token, score);
//    }
//
//    public void removeExpiredTokens() {
//        long now = System.currentTimeMillis() / 1000L;
//        redisTemplate.opsForZSet().removeRangeByScore(TOKENS_KEY, 0, now);
//    }
//
//    public boolean tokenBlacklisted(String token) {
//        Double score = redisTemplate.opsForZSet().score(TOKENS_KEY, token);
//        if (score == null) {
//            return false;
//        }
//        long now = System.currentTimeMillis() / 1000L;
//        return score > now;
//    }
//
//    public void removeTokenFromBlacklist(String token) {
//        redisTemplate.opsForZSet().remove(TOKENS_KEY, token);
//    }
//
//    @Scheduled(fixedDelay = 86400000) // every 24 hours
//    public void cleanUp() {
//        removeExpiredTokens();
//    }
//}

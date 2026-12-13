package com.application.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class JwtTokenRevocationService {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String REVOKED_LIST = "revoked" ;

    public void revokeToken(String tokenId , Instant tokenExpiry){
        Duration toLive = Duration.between(Instant.now(), tokenExpiry);
        if(toLive.isNegative() || toLive.isZero()){
            return;
        }
        redisTemplate.opsForValue().set(
                "token has been revoked",
                REVOKED_LIST + tokenId,
                toLive
        );
    }

    public Boolean isRevoked(String tokenId){
        return Boolean.TRUE.equals(redisTemplate.hasKey(REVOKED_LIST + tokenId));
    }
}

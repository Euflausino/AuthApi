package com.euflausino.securityapi.adapter.out.cache;

import com.euflausino.securityapi.application.ports.out.IRemoveTokenOut;
import com.euflausino.securityapi.application.ports.out.ISaveTokenOut;
import com.euflausino.securityapi.application.ports.out.ISearchEmailByTokenOut;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;

@Repository
public class Redis implements ISaveTokenOut, ISearchEmailByTokenOut, IRemoveTokenOut {

    private final RedisTemplate<String, String> redisTemplate;

    public Redis(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void saveToken(String token, String email) {
        redisTemplate.opsForValue()
                .set("reset:" + token, email, 5, TimeUnit.MINUTES);
    }

    @Override
    public String searchEmailByToken(String token) {
        return redisTemplate.opsForValue().get("reset:" + token);
    }

    @Override
    public void removerToken(String token) {
        redisTemplate.delete("reset:" + token);
    }

}

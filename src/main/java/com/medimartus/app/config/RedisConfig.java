package com.medimartus.app.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class RedisConfig {
    private final Logger logger = LoggerFactory.getLogger(RedisConfig.class);
    @Autowired
    private RedisTemplate<String, ?> redisTemplate;
    @Value(value = "${cache.hash.key}")
    private String redisHashKey;

    public void saveDataToRedis(String data, String redisKey, int days){
        logger.info("entry in save to redis");
        try{
            if(redisTemplate.hasKey(redisKey)) {
                redisTemplate.opsForHash().delete(redisKey, redisHashKey);
                logger.info("delete key from redis {}", redisKey);
            }
            redisTemplate.opsForHash().put(redisKey, redisHashKey, data);
            redisTemplate.expire(redisKey, Duration.ofDays(days));
            logger.info("save data to redis {}", redisKey);
        } catch (Exception e) {
            logger.info("error in save redis connection {}", redisKey);
        }
    }

    public String getDataFromRedis(String redisKey){
        logger.info("entry in get data from redis");
        String data = null;
        try{
            data = (String) redisTemplate.opsForHash().get(redisKey, redisHashKey);
            logger.info("get data from redis {}", redisKey);
        } catch (Exception e) {
            logger.info("error in get redis connection {}", redisKey);
        }
        return data;
    }
}

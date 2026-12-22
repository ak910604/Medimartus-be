package com.medimartus.app.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.config.RedisConfig;
import com.medimartus.app.entity.HealthIssueEntity;
import com.medimartus.app.repository.HealthIssueRepo;
import com.medimartus.app.utils.ObjectMapperUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class HealthIssueDao {
    private final Logger logger = LoggerFactory.getLogger(HealthIssueDao.class);
    private final static String topHealthIssueKey = "KEY_TOP_HEALTH_ISSUE";
    private final static String allHealthIssueKey = "KEY_ALL_HEALTH_ISSUE";

    @Autowired
    private RedisConfig redisConfig;
    @Value(value = "${cache.product.ttl}")
    private int productTtl;
    @Autowired
    private ObjectMapperUtil objectMapperUtil;
    @Autowired
    private HealthIssueRepo healthIssueRepo;

    public List<HealthIssueEntity> getTopHealthIssue() throws JsonProcessingException {
        logger.info("getTopHealthIssue");
        List<HealthIssueEntity> healthIssueEntities = new ArrayList<>();
        String healthIssueData = redisConfig.getDataFromRedis(topHealthIssueKey);
        if(null == healthIssueData) {
            logger.info("save top product category");
            healthIssueEntities = healthIssueRepo.findAllByTopHealth(Boolean.TRUE);
            if(!healthIssueEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(healthIssueEntities), topHealthIssueKey, productTtl);
        } else {
            healthIssueEntities = objectMapperUtil.unwrapHealthIssue(healthIssueData);
        }
        return healthIssueEntities;
    }

    public List<HealthIssueEntity> getAllHealthIssue() throws JsonProcessingException {
        logger.info("getAllCategory");
        List<HealthIssueEntity> healthIssueEntities = new ArrayList<>();
        String healthIssueData = redisConfig.getDataFromRedis(allHealthIssueKey);
        if(null == healthIssueData) {
            logger.info("save all product category");
            healthIssueEntities = healthIssueRepo.findAll();
            if(!healthIssueEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(healthIssueEntities), allHealthIssueKey, productTtl);
        } else {
            healthIssueEntities = objectMapperUtil.unwrapHealthIssue(healthIssueData);
        }
        return healthIssueEntities;
    }
}

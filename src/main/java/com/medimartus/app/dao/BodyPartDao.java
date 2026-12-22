package com.medimartus.app.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.config.RedisConfig;
import com.medimartus.app.entity.BodyPartEntity;
import com.medimartus.app.repository.BodyPartRepo;
import com.medimartus.app.utils.ObjectMapperUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BodyPartDao {
    private final Logger logger = LoggerFactory.getLogger(BodyPartDao.class);
    private final static String topBodyPartKey = "KEY_TOP_BODY_PART";
    private final static String allBodyPartKey = "KEY_ALL_BODY_PART";

    @Autowired
    private RedisConfig redisConfig;
    @Value(value = "${cache.product.ttl}")
    private int productTtl;
    @Autowired
    private ObjectMapperUtil objectMapperUtil;
    @Autowired
    private BodyPartRepo bodyPartRepo;

    public List<BodyPartEntity> getTopBodyPart() throws JsonProcessingException {
        logger.info("getTopBodyPart");
        List<BodyPartEntity> bodyPartEntities = new ArrayList<>();
        String bodyPartData = redisConfig.getDataFromRedis(topBodyPartKey);
        if(null == bodyPartData) {
            logger.info("save top body part");
            bodyPartEntities = bodyPartRepo.findAllByTopPart(Boolean.TRUE);
            if(!bodyPartEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(bodyPartEntities), topBodyPartKey, productTtl);
        } else {
            bodyPartEntities = objectMapperUtil.unwrapBodyPart(bodyPartData);
        }
        return bodyPartEntities;
    }

    public List<BodyPartEntity> getAllBodyPart() throws JsonProcessingException {
        logger.info("getAllBodyPart");
        List<BodyPartEntity> bodyPartEntities = new ArrayList<>();
        String bodyPartData = redisConfig.getDataFromRedis(allBodyPartKey);
        if(null == bodyPartData) {
            logger.info("save all body part");
            bodyPartEntities = bodyPartRepo.findAll();
            if(!bodyPartEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(bodyPartEntities), allBodyPartKey, productTtl);
        } else {
            bodyPartEntities = objectMapperUtil.unwrapBodyPart(bodyPartData);
        }
        return bodyPartEntities;
    }
}

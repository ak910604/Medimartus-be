package com.medimartus.app.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.config.RedisConfig;
import com.medimartus.app.entity.BrandEntity;
import com.medimartus.app.repository.BrandRepo;
import com.medimartus.app.utils.ObjectMapperUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BrandDao {
    private final Logger logger = LoggerFactory.getLogger(BrandDao.class);
    private final static String topBrandKey = "KEY_TOP_BRAND";
    private final static String allBrandKey = "KEY_ALL_BRAND";

    @Autowired
    private RedisConfig redisConfig;
    @Value(value = "${cache.product.ttl}")
    private int productTtl;
    @Autowired
    private ObjectMapperUtil objectMapperUtil;
    @Autowired
    private BrandRepo brandRepo;

    public List<BrandEntity> getTopBrand() throws JsonProcessingException {
        logger.info("getTopBrand");
        List<BrandEntity> brandEntities = new ArrayList<>();
        String brandData = redisConfig.getDataFromRedis(topBrandKey);
        if(null == brandData) {
            logger.info("save top brand");
            brandEntities = brandRepo.findAllByTopBrand(Boolean.TRUE);
            if(!brandEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(brandEntities), topBrandKey, productTtl);
        } else {
            brandEntities = objectMapperUtil.unwrapBrand(brandData);
        }
        return brandEntities;
    }

    public List<BrandEntity> getAllBrand() throws JsonProcessingException {
        logger.info("getAllBrand");
        List<BrandEntity> brandEntities = new ArrayList<>();
        String brandData = redisConfig.getDataFromRedis(allBrandKey);
        if(null == brandData) {
            logger.info("save all brand");
            brandEntities = brandRepo.findAll();
            if(!brandEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(brandEntities), allBrandKey, productTtl);
        } else {
            brandEntities = objectMapperUtil.unwrapBrand(brandData);
        }
        return brandEntities;
    }
}

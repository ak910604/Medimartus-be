package com.medimartus.app.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.config.RedisConfig;
import com.medimartus.app.entity.ProductCategoryEntity;
import com.medimartus.app.repository.ProductCategoryRepo;
import com.medimartus.app.utils.ObjectMapperUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductCategoryDao {
    private final Logger logger = LoggerFactory.getLogger(ProductCategoryDao.class);
    private final static String topProductCategoryKey = "KEY_TOP_PRODUCT_CATEGORY";
    private final static String allProductCategoryKey = "KEY_ALL_PRODUCT_CATEGORY";

    @Autowired
    private RedisConfig redisConfig;
    @Value(value = "${cache.product.ttl}")
    private int productTtl;
    @Autowired
    private ObjectMapperUtil objectMapperUtil;
    @Autowired
    private ProductCategoryRepo productCategoryRepo;

    public List<ProductCategoryEntity> getTopCategory() throws JsonProcessingException {
        logger.info("getTopCategory");
        List<ProductCategoryEntity> categoryEntities = new ArrayList<>();
        String productCategoryData = redisConfig.getDataFromRedis(topProductCategoryKey);
        if(null == productCategoryData) {
            logger.info("save top product category");
            categoryEntities = productCategoryRepo.findAllByTopCategory(Boolean.TRUE);
            if(!categoryEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(categoryEntities), topProductCategoryKey, productTtl);
        } else {
            categoryEntities = objectMapperUtil.unwrapProductCategory(productCategoryData);
        }
        return categoryEntities;
    }

    public List<ProductCategoryEntity> getAllCategory() throws JsonProcessingException {
        logger.info("getAllCategory");
        List<ProductCategoryEntity> categoryEntities = new ArrayList<>();
        String productCategoryData = redisConfig.getDataFromRedis(allProductCategoryKey);
        if(null == productCategoryData) {
            logger.info("save all product category");
            categoryEntities = productCategoryRepo.findAll();
            if(!categoryEntities.isEmpty())
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(categoryEntities), allProductCategoryKey, productTtl);
        } else {
            categoryEntities = objectMapperUtil.unwrapProductCategory(productCategoryData);
        }
        return categoryEntities;
    }
}

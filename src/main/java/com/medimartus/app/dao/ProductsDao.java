package com.medimartus.app.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.config.RedisConfig;
import com.medimartus.app.entity.ProductEntity;
import com.medimartus.app.repository.ProductRepository;
import com.medimartus.app.utils.ObjectMapperUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ProductsDao {
    private final Logger logger = LoggerFactory.getLogger(ProductsDao.class);
    private final static String redisKey = "PRODUCT_DATA_";

    @Autowired
    private RedisConfig redisConfig;
    @Value(value = "${cache.product.ttl}")
    private int productTtl;
    @Autowired
    private ObjectMapperUtil objectMapperUtil;
    @Autowired
    private ProductRepository productRepository;

    public ProductEntity getProductByProductKey(String productKey) throws JsonProcessingException {
        logger.info("getProductByProductKey {}", productKey);
        ProductEntity productEntity = new ProductEntity();
        String productData = redisConfig.getDataFromRedis(redisKey+productKey);
        if(null == productData) {
            logger.info("save data to database {}", productKey);
            productEntity = productRepository.findByProductKey(productKey);
            if(null != productEntity)
                redisConfig.saveDataToRedis(objectMapperUtil.wrapData(productEntity), redisKey+productKey, productTtl);
        } else {
            productEntity = objectMapperUtil.unwrapData(productData);
        }
        return productEntity;
    }
}

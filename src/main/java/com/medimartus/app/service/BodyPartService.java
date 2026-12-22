package com.medimartus.app.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dao.BodyPartDao;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.entity.BodyPartEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BodyPartService {
    @Autowired
    private BodyPartDao bodyPartDao;
    public DefaultListResponse getTopBodyPart() throws JsonProcessingException {
        List<BodyPartEntity> bodyPartEntities = bodyPartDao.getTopBodyPart();
        return new DefaultListResponse(bodyPartEntities.size(), bodyPartEntities.stream()
                .collect(Collectors.toMap(
                        BodyPartEntity::getPartValue,
                        BodyPartEntity::getPartKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ))
        );
    }

    public DefaultListResponse getAllBodyPart() throws JsonProcessingException {
        List<BodyPartEntity> bodyPartEntities = bodyPartDao.getAllBodyPart();
        return new DefaultListResponse(bodyPartEntities.size(), bodyPartEntities.stream()
                .collect(Collectors.toMap(
                        BodyPartEntity::getPartValue,
                        BodyPartEntity::getPartKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ))
        );
    }
}

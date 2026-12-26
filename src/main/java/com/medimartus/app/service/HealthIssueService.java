package com.medimartus.app.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.medimartus.app.dao.BodyPartDao;
import com.medimartus.app.dao.HealthIssueDao;
import com.medimartus.app.dto.category.CategoryResponse;
import com.medimartus.app.dto.category.DefaultListResponse;
import com.medimartus.app.entity.HealthIssueEntity;
import com.medimartus.app.entity.HealthIssueEntity;
import com.medimartus.app.utils.DefaultMapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class HealthIssueService {
    @Autowired
    private HealthIssueDao healthIssueDao;
    @Autowired
    private DefaultMapperUtil defaultMapperUtil;

    public CategoryResponse.DataListResponse getTopHealthIssue() throws JsonProcessingException {
        List<HealthIssueEntity> allHealthIssue = healthIssueDao.getTopHealthIssue();
        return defaultMapperUtil.convert(allHealthIssue.stream()
                .collect(Collectors.toMap(
                        HealthIssueEntity::getHealthValue,
                        HealthIssueEntity::getHealthKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                )));
    }

    public DefaultListResponse getAllHealthIssue() throws JsonProcessingException {
        List<HealthIssueEntity> allHealthIssue = healthIssueDao.getAllHealthIssue();
        return new DefaultListResponse(allHealthIssue.size(), allHealthIssue.stream()
                .collect(Collectors.toMap(
                        HealthIssueEntity::getHealthValue,
                        HealthIssueEntity::getHealthKey,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ))
        );
    }
}

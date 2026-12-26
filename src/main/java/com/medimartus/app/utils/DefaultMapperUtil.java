package com.medimartus.app.utils;

import com.medimartus.app.dto.category.CategoryResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class DefaultMapperUtil {
    public CategoryResponse.DataListResponse convert(Map<String, String> iconLookup) {


        List<CategoryResponse.DataItem> dataList = iconLookup.values().stream()
                .map(s -> new CategoryResponse.DataItem(
                        s,
                        "Thermometer"
                ))
                .toList();

        return new CategoryResponse.DataListResponse(iconLookup.size(), dataList);
    }
}

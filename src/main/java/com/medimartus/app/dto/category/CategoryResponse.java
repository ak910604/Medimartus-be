package com.medimartus.app.dto.category;

import java.util.List;
import java.util.Map;

public class CategoryResponse {
    // Input JSON structure
    public record KeyMapResponse(int total, Map<String, String> keyMap) {}

    // Output JSON structures
    public record DataItem(String name, String key, String icon) {}

    public record DataListResponse(int total, List<DataItem> dataList) {}
}

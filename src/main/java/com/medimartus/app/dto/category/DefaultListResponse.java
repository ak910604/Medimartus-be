package com.medimartus.app.dto.category;

import java.util.LinkedHashMap;

public record DefaultListResponse(
        int total,
        LinkedHashMap<String, String> keyMap
) {
}

package com.medimartus.app.dto.google;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record RecaptchaVerifyResponse(
        boolean success,
        Double score,
        String action,
        String hostname,
        @JsonProperty("error-codes") List<String> errorCodes
) {}

package com.medimartus.app.restClient;

import com.medimartus.app.dto.google.RecaptchaVerifyResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

@Service
public class RecaptchaService {

    private final RestClient restClient;
    private final String secretKey;
    private final String verifyUrl;
    private final double scoreThreshold;

    public RecaptchaService(
            @Value("${google.recaptcha.secret}") String secretKey,
            @Value("${google.recaptcha.verify-url}") String verifyUrl,
            @Value("${google.recaptcha.score-threshold:0.5}") double scoreThreshold) {
        this.restClient = RestClient.create();
        this.secretKey = secretKey;
        this.verifyUrl = verifyUrl;
        this.scoreThreshold = scoreThreshold;
    }

    public boolean isValidToken(String captchaToken) {
        if (captchaToken == null || captchaToken.isBlank()) {
            return false;
        }

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("secret", secretKey);
        formData.add("response", captchaToken);

        RecaptchaVerifyResponse response = restClient.post()
                .uri(verifyUrl)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(formData)
                .retrieve()
                .body(RecaptchaVerifyResponse.class);

        if (response == null || !response.success()) {
            return false;
        }

        // For reCAPTCHA v3, also check the risk score (0.0 = bot, 1.0 = human)
        return response.score() == null || response.score() >= scoreThreshold;
    }
}

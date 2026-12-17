package com.medimartus.app.controllerAdvice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medimartus.app.config.AesGcmUtil;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdviceAdapter;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@RestControllerAdvice
public class PayloadEncryptionAdvice extends RequestBodyAdviceAdapter implements ResponseBodyAdvice<Object> {

    private final ObjectMapper objectMapper;
    // In production, decrypt this per-request using your RSA Private Key from a header
    private final byte[] staticDemoAesKey = Base64.getDecoder().decode("YOUR_32_BYTE_BASE64_AES_KEY==");

    public PayloadEncryptionAdvice(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    // 1. Decrypt Incoming Request Body
    @Override
    public boolean supports(MethodParameter methodParameter, Type targetType,
                            Class<? extends HttpMessageConverter<?>> converterType) {
        return true; // Or check for a custom @EncryptedEndpoint annotation
    }

    @Override
    public HttpInputMessage beforeBodyRead(HttpInputMessage inputMessage, MethodParameter parameter,
                                           Type targetType, Class<? extends HttpMessageConverter<?>> converterType) throws IOException {
        try {
            String encryptedBody = new String(inputMessage.getBody().readAllBytes(), StandardCharsets.UTF_8);
            // Strip quotes if sent as a JSON string
            encryptedBody = encryptedBody.replace("\"", "");

            String decryptedJson = AesGcmUtil.decrypt(encryptedBody, staticDemoAesKey);
            InputStream decryptedStream = new ByteArrayInputStream(decryptedJson.getBytes(StandardCharsets.UTF_8));

            return new HttpInputMessage() {
                @Override
                public InputStream getBody() { return decryptedStream; }
                @Override
                public HttpHeaders getHeaders() { return inputMessage.getHeaders(); }
            };
        } catch (Exception e) {
            throw new RuntimeException("Failed to decrypt request payload", e);
        }
    }

    // 2. Encrypt Outgoing Response Body
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> converterType,
                                  ServerHttpRequest request, ServerHttpResponse response) {
        try {
            String jsonResponse = objectMapper.writeValueAsString(body);
            return AesGcmUtil.encrypt(jsonResponse, staticDemoAesKey);
        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt response payload", e);
        }
    }
}


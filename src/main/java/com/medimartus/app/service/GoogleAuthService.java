package com.medimartus.app.service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.medimartus.app.dto.google.GoogleSignInRequest;
import com.medimartus.app.dto.google.GoogleSignInResponse;
import com.medimartus.app.entity.EmailLoginEntity;
import com.medimartus.app.repository.EmailLoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

@Service
public class GoogleAuthService {

    @Autowired
    private EmailLoginRepository emailLoginRepository;
    @Autowired
    private GoogleIdTokenVerifier verifier;

    public GoogleAuthService(
            @Value("${google.oauth.client-id}") String googleClientId) {
        this.verifier = new GoogleIdTokenVerifier.Builder(
                new NetHttpTransport(),
                GsonFactory.getDefaultInstance())
                .setAudience(Collections.singletonList(googleClientId))
                .build();
    }

    @Transactional
    public GoogleSignInResponse authenticateWithGoogle(GoogleSignInRequest request) {
        GoogleIdToken idToken;
        try {
            idToken = verifier.verify(request.getIdToken());
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to verify Google ID token", e);
        }

        if (idToken == null) {
            throw new IllegalArgumentException("Invalid or expired Google ID token");
        }

        GoogleIdToken.Payload payload = idToken.getPayload();
        String googleId = payload.getSubject();
        String email = payload.getEmail();
        String name = (String) payload.get("name");
        String pictureUrl = (String) payload.get("picture");

        // Look up existing user by Google ID first, then fall back to email
        Optional<EmailLoginEntity> existingUser = emailLoginRepository.findByGoogleId(googleId)
                .or(() -> emailLoginRepository.findByEmail(email));

        boolean isNewUser = existingUser.isEmpty();
        EmailLoginEntity user = existingUser.orElseGet(EmailLoginEntity::new);

        if (isNewUser) {
            user.setCreatedAt(LocalDateTime.now());
            user.setAuthProvider("GOOGLE");
        }

        user.setGoogleId(googleId);
        user.setEmail(email);
        user.setFullName(name);
        user.setPictureUrl(pictureUrl);
        user.setLastLoginAt(LocalDateTime.now());

        EmailLoginEntity savedUser = emailLoginRepository.save(user);

        // Replace this placeholder with your JWT token generator
        String appToken = "jwt-placeholder-" + UUID.randomUUID();

        return new GoogleSignInResponse(
                savedUser.getUserId(),
                savedUser.getEmail(),
                savedUser.getFullName(),
                savedUser.getPictureUrl(),
                appToken, "CUSTOMER"
        );
    }

    public GoogleIdToken.Payload verifyToken(String idTokenString)
            throws GeneralSecurityException, IOException {
        if (idTokenString == null || idTokenString.isBlank()) {
            throw new IllegalArgumentException("Google ID token must not be empty");
        }

        GoogleIdToken idToken = verifier.verify(idTokenString);
        if (idToken == null) {
            throw new IllegalArgumentException("Invalid or expired Google ID token");
        }

        return idToken.getPayload();
    }
}


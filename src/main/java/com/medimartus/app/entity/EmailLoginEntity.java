package com.medimartus.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "email_logins")
public class EmailLoginEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "user_id")
        private Integer userId;

        @Column(name = "google_id", unique = true)
        private String googleId;

        @Column(name = "email", unique = true, nullable = false)
        private String email;

        @Column(name = "full_name")
        private String fullName;

        @Column(name = "picture_url", length = 500)
        private String pictureUrl;

        @Column(name = "auth_provider", nullable = false)
        private String authProvider; // e.g., "GOOGLE" or "MOBILE_OTP"

        @Column(name = "created_at")
        private LocalDateTime createdAt;

        @Column(name = "last_login_at")
        private LocalDateTime lastLoginAt;
}

package com.medimartus.app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "health_issue")
public class HealthIssueEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "health_id")
    private Integer healthId;

    @Column(name = "health_key", nullable = false)
    private String healthKey;

    @Column(name = "health_value", nullable = false)
    private String healthValue;

    @Column(name = "health_icon", nullable = false)
    private String healthIcon;

    @Column(name = "top_health")
    private boolean topHealth;
}

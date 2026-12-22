package com.medimartus.app.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "body_part")
public class BodyPartEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "part_id")
    private Integer partId;

    @Column(name = "part_key", nullable = false)
    private String partKey;

    @Column(name = "part_value", nullable = false)
    private String partValue;

    @Column(name = "top_part")
    private boolean topPart;
}

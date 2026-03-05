package com.leanquiz.common.base;

import java.sql.Timestamp;
import java.util.UUID;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // Changed to UUID

    private String status;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private UUID createdBy;
    private UUID updatedBy;
    private boolean isDeleted;
}

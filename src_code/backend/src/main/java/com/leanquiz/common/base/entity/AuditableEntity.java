package com.leanquiz.common.base.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class AuditableEntity extends BaseEntity {

    @Column(name = "created_by", nullable = true, updatable = false)
    private UUID createdBy;

    @Column(name = "updated_by", nullable = true)
    private UUID updatedBy;
}

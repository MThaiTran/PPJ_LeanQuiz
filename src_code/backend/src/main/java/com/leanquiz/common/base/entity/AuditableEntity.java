package com.leanquiz.common.base.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@MappedSuperclass
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public abstract class AuditableEntity extends BaseEntity {

    @Column(name = "created_by", nullable = true, updatable = false)
    private UUID createdBy;

    @Column(name = "updated_by", nullable = true)
    private UUID updatedBy;
}

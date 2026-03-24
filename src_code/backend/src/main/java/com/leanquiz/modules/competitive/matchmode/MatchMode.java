package com.leanquiz.modules.competitive.matchmode;

import com.leanquiz.common.base.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "match_mode")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class MatchMode extends AuditableEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}

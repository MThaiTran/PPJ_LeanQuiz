package com.leanquiz.modules.competitive.h2hstat;

import com.leanquiz.common.base.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "h2h_stat")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class H2HStat extends BaseEntity {

    @Column(name = "user1_id")
    private String user1Id;

    @Column(name = "user2_id")
    private String user2Id;

    @Column(name = "h2h_score_user1")
    @Builder.Default
    private int h2hScroreUser1 = 0;

    @Column(name = "h2h_score_user2")
    @Builder.Default
    private int h2hScroreUser2 = 0;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}

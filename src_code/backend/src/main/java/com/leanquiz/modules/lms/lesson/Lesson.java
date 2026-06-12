package com.leanquiz.modules.lms.lesson;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.modules.lms.chapter.Chapter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "chapter")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Lesson extends AuditableEntity {
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "order_index", nullable = false)
    private String orderIndex;

    @Column(name = "pass_threshold_percentage", nullable = false)
    private float passThresholdPercentage;

    @Column(name = "gem_reward", nullable = false)
    private int gemReward;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chapter_id", nullable = false)
    private Chapter chapter;
}

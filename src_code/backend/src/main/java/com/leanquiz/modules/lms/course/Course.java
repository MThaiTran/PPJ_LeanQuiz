package com.leanquiz.modules.lms.course;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.modules.lms.chapter.Chapter;
import com.leanquiz.modules.lms.subject.Subject;
import jakarta.persistence.*;
import jakarta.persistence.criteria.Fetch;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Table(name = "course")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Course extends AuditableEntity{

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "entry_score", nullable = false)
    private int entryScore;

    @Column(name = "exit_score", nullable = false)
    private int exitScore;

    @Column(name = "order_index", nullable = false)
    private int orderIndex;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @OneToMany(
        mappedBy = "course",
        cascade = {CascadeType.MERGE, CascadeType.PERSIST}
    )
    private List<Chapter> chapters;

}

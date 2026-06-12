package com.leanquiz.modules.lms.chapter;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.modules.lms.course.Course;
import com.leanquiz.modules.lms.lesson.Lesson;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Table(name = "chapter")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Chapter extends AuditableEntity {
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "order_index", nullable = false)
    private String orderIndex;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @OneToMany(
        mappedBy = "chapter",
        cascade = {CascadeType.MERGE, CascadeType.PERSIST}
    )
    private List<Lesson> lessons;
}

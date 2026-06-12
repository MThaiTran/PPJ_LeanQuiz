package com.leanquiz.modules.lms.subject;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.modules.lms.course.Course;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Table(name = "subject")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Subject extends AuditableEntity  {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "image_url")
    private String imageUrl;

    @OneToMany(
        mappedBy = "subject",
        cascade = {CascadeType.MERGE, CascadeType.PERSIST}
    )
    private List<Course> courses;

}

package com.leanquiz.modules.competitive.matchquestion;

import com.leanquiz.common.base.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "match_question")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class MatchQuestion extends BaseEntity {

    @Column(name = "match_room_id")
    private UUID matchRoomId;

    @Column(name = "question_id")
    private UUID questionId;

    @Column(name = "order_index")
    private int orderIndex;
}

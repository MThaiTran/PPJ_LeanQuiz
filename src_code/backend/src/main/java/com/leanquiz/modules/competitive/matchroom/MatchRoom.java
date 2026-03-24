package com.leanquiz.modules.competitive.matchroom;

import com.leanquiz.common.base.entity.AuditableEntity;
import com.leanquiz.common.constants.MatchRoomStatusConstant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "match_room")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class MatchRoom extends AuditableEntity {

    @Column(name = "match_mode_id")
    private UUID matchModeId;

    @Column(name = "start_time")
    private Timestamp startTime;

    @Column(name = "room_status")
    @Builder.Default
    private String roomStatus = MatchRoomStatusConstant.WAITING;

    @Column(name = "room_id")
    private String roomId;

    @Column(name = "room_level")
    @Builder.Default
    private int roomLevel = 1;

    @Column(name = "room_capacity")
    @Builder.Default
    private int roomCapacity = 2;

    @Column(name = "room_elo")
    @Builder.Default
    private int roomElo = 0;

    @Column(name = "number_of_questions")
    @Builder.Default
    private int numberOfQuestions = 5;

    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
}

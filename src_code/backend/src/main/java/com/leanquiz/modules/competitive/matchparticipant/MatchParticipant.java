package com.leanquiz.modules.competitive.matchparticipant;

import com.leanquiz.common.base.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "match_participant")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class MatchParticipant extends BaseEntity {

    @Column(name = "match_room_id")
    private UUID matchRoomId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "score")
    @Builder.Default
    private int score = 0;

    @Column(name = "rank_position")
    private int rankPosition;

    @Column(name = "elo_change")
    @Builder.Default
    private int eloChange = 0;
}

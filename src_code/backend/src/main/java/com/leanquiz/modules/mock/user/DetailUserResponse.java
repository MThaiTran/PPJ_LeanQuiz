package com.leanquiz.modules.mock.user;

import java.util.List;
import java.util.UUID;

import com.leanquiz.modules.economy.useritem.dtos.DetailUserItemResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetailUserResponse {
    private String username;
    private String email;
    private String passwordHash;
    private UUID roleId;
    private String avatarUrl;
    private Integer gemBalance = 0;
    private Integer streakCount = 0;
    private boolean isDeleted = false;
    private String status = "ACTIVE";
    private List<DetailUserItemResponse> userItems;
}

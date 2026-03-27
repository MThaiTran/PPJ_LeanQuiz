package com.leanquiz.modules.mock.user;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.leanquiz.common.exception.AppException;
import com.leanquiz.common.exception.ErrorCode;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public DetailUserResponse getUserItemsByUserId(UUID userId) {
        User user = userRepository
                .findUserItemsByUserId(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        return userMapper.toDetailResponse(user);
    }
}

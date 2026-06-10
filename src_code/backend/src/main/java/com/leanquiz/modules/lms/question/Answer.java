package com.leanquiz.modules.lms.question;

import java.util.HashMap;
import java.util.Map;

import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Answer {

    @Field("content")
    private String content;

    @Field("is_correct")
    private boolean isCorrect;

    private Map<String, Object> dynamicData = new HashMap<>();
}

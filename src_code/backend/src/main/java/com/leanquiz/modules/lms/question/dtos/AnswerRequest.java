package com.leanquiz.modules.lms.question.dtos;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AnswerRequest {
    //    @NotBlank(message = "LMS_QUESTION_ANSWER_CONTENT_REQUIRED")
    private String content;

    @JsonProperty("isCorrect")
    private boolean isCorrect;

    private Map<String, Object> dynamicData = new HashMap<>();

    @JsonAnySetter
    public void addDynamicData(String key, Object value) {
        if (this.dynamicData == null) {
            this.dynamicData = new HashMap<>();
        }
        this.dynamicData.put(key, value);
    }

    @JsonAnyGetter
    public Map<String, Object> getDynamicData() {
        return dynamicData;
    }
}

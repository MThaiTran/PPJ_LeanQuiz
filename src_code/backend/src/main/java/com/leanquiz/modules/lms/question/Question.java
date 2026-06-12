package com.leanquiz.modules.lms.question;

import java.util.List;

import jakarta.persistence.Id;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "question")
public class Question {
    @Id
    private String id;

    @Field("content")
    private String content;

    @Field("question_type")
    @JsonProperty("questionType")
    private String questionType;

    @Field("level")
    private int level;

    @Field("answers")
    private List<Answer> answers;
}

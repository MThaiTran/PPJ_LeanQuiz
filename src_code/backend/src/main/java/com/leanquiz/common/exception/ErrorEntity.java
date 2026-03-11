package com.leanquiz.common.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorEntity {
    private String detailMessage;
    private String className;
    private StackTraceElement[] stackTrace;
}

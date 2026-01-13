package com.example.mini1.type;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    LIMIT_EXCEEDED_USER(HttpStatus.BAD_REQUEST, "더 이상 사용자가 가입할 수 없습니다."),
    DUPLICATE_NAME(HttpStatus.BAD_REQUEST, "이름이 중복됩니다."),
    INVALID_NAME(HttpStatus.BAD_REQUEST, "이름은 2글자 이상이어야 합니다.");

    private final HttpStatus status;
    private final String description;
}

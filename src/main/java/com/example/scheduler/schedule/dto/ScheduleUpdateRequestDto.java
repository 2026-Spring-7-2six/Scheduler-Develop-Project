package com.example.scheduler.schedule.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Size;

public record ScheduleUpdateRequestDto (
    @Size(max = 100, message = "제목은 100자 이내여야 합니다.")
    String title,

    @Size(max = 10000, message = "내용은 10,000자 이내로 작성해 주세요.")
    String content
) {
    @AssertTrue(message = "제목 또는 내용 중 하나는 입력해야 합니다.")
    public boolean isTitleOrContentProvided() {
        boolean hasTitle = title != null && !title.isBlank();
        boolean hasContent = content != null && !content.isBlank();
        return hasTitle || hasContent;
    }
}
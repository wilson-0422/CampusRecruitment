package com.recruit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class InterviewDTO {
    @NotNull(message = "申请不能为空")
    private Long applicationId;

    private String interviewer;

    @NotBlank(message = "面试类型不能为空")
    private String interviewType;

    @NotNull(message = "面试时间不能为空")
    private LocalDateTime scheduledTime;

    private String location;
    private String description;
    private String status;
}
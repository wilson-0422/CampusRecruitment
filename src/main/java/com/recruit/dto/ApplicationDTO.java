package com.recruit.dto;

import lombok.Data;

@Data
public class ApplicationDTO {
    private Long jobId;
    private Long studentId;
    private Long resumeId;
    private String status;
}
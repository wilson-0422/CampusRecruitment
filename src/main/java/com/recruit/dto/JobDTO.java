package com.recruit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class JobDTO {
    @NotBlank(message = "岗位名称不能为空")
    private String title;

    @NotNull(message = "公司不能为空")
    private Long companyId;

    private String department;
    private String category;
    private String location;
    private String description;
    private String requirement;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private Integer headcount;
    private String education;
    private String status;
    private LocalDate publishDate;
}
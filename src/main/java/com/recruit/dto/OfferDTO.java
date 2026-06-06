package com.recruit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class OfferDTO {
    @NotNull(message = "申请不能为空")
    private Long applicationId;

    private BigDecimal salary;
    private String position;
    private String department;
    private LocalDate startDate;
    private String description;

    @NotBlank(message = "状态不能为空")
    private String status;
}
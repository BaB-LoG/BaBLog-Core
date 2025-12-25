package com.ssafy.bablog.goal.service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GoalUpdateCommand {

    private String title;
    private BigDecimal targetValue;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal clickPerProgress;
}

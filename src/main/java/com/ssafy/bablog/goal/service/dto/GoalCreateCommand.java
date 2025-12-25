package com.ssafy.bablog.goal.service.dto;

import com.ssafy.bablog.goal.domain.GoalType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class GoalCreateCommand {

    private String title;
    private GoalType goalType;
    private BigDecimal targetValue;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal clickPerProgress;
}

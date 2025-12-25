package com.ssafy.bablog.goal_history.service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TodaySummary {

    private int dailyCompleted;
    private int dailyInProgress;
    private double dailyAchievementRate;

    private int weeklyTotal;
    private int weeklyCompleted;
    private double weeklyAchievementRate;
}

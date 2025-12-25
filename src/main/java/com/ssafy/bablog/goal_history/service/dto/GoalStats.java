package com.ssafy.bablog.goal_history.service.dto;

import com.ssafy.bablog.goal.domain.GoalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoalStats {
    private Long goalId;
    private String title;
    private int maxStreak;
    private double avgAchievementRate;
    private GoalType goalType;
}

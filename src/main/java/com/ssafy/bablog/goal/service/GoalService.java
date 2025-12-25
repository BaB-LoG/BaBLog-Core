package com.ssafy.bablog.goal.service;

import com.ssafy.bablog.goal.domain.GoalType;
import com.ssafy.bablog.goal.service.dto.GoalCreateCommand;
import com.ssafy.bablog.goal.service.dto.GoalResult;
import com.ssafy.bablog.goal.service.dto.GoalUpdateCommand;

import java.util.List;

public interface GoalService {
    GoalResult createGoal(Long memberId, GoalCreateCommand command);

    List<GoalResult> getGoals(Long memberId, GoalType goalType);

    GoalResult getGoal(Long memberId, Long goalId);

    GoalResult updateGoal(Long memberId, Long goalId, GoalUpdateCommand command);

    void deleteGoal(Long memberId, Long goalId);

    GoalResult increaseProgress(Long memberId, Long goalId);

    GoalResult decreaseProgress(Long memberId, Long goalId);
}

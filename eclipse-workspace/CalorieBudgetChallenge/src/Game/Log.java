package Game;

import Exceptions.ExceedsGoalException;
import Model.FoodItem;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents one day of tracking in the Calorie Budget app.
 * Gamifies the tracking experience by calculating accuracy to goal.
 */

public class Log {

    public enum ScoreTier { PERFECT, GREAT, OKAY, TOO_LOW, BUSTED }

    private final int calorieGoal; 
    private final List<FoodItem> eaten;       
    private boolean roundOver;
    private ScoreTier result;

    // accuracy range
    public static final int PERFECT_RANGE = 50;
    public static final int GREAT_RANGE = 100;
    public static final int OKAY_RANGE = 200;
    public static final int TOO_LOW_DIFF = 300;

    // gamification points based on accuracy range to target cal
    public static final int PERFECT_PTS = 100;
    public static final int GREAT_PTS = 75;
    public static final int OKAY_PTS = 50;
    public static final int TOO_LOW_PTS = 25;
    public static final int BUSTED_PTS = 0;

    // constructor

    // starts a new daily log requiring a specific calorie goal.
    public Log(int calorieGoal) {
        this.calorieGoal = calorieGoal;
        this.eaten = new ArrayList<>();
        this.roundOver = false;
        this.result = null;
    }

    // Getters
    public int getCalorieGoal() {
    	return calorieGoal;
    }
    
    public List<FoodItem> getEaten() {
    	return new ArrayList<>(eaten);
    }
    
    public boolean isRoundOver() {
    	return roundOver; 
    }
    
    public ScoreTier getResult() {
    	return result;
    }

    public int getTotalCalories() {
        return eaten.stream().mapToInt(FoodItem::getCalories).sum();
    }

    public int getCaloriesRemaining() {
        return calorieGoal - getTotalCalories();
    }

    public double getTotalProtein() {
    	return eaten.stream().mapToDouble(FoodItem::getProtein).sum();
    }
    
    public double getTotalCarbs() {
    	return eaten.stream().mapToDouble(FoodItem::getCarbs).sum();
    }
    
    public double getTotalFat() {
    	return eaten.stream().mapToDouble(FoodItem::getFat).sum(); 
    }

    // app actions

    /**
     * Logs a food item for the current day.
     * Throws InvalidNutritionException for bad data.
     * Throws ExceedsGoalException if total goes 200+ over the personalized goal.
     */
    public void eatFood(FoodItem food) throws ExceedsGoalException {
        eaten.add(food);

        int over = getTotalCalories() - calorieGoal;
        if (over > OKAY_RANGE) {
            throw new ExceedsGoalException(getTotalCalories(), calorieGoal, over);
        }
    }

    // Undo the last food logged. Returns the removed item, or null if empty
    public FoodItem undoLast() {
        if (eaten.isEmpty()) 
        	return null;
        return eaten.remove(eaten.size() - 1);
    }

    // calculate the day's tracking and calculate score tier
    public ScoreTier finalise() {
        roundOver = true;
        
        int totalCals = getTotalCalories();
        int diff = Math.abs(getTotalCalories() - calorieGoal);
        int under = calorieGoal - getTotalCalories();
        
        if (totalCals == 0) {
            result = ScoreTier.BUSTED;
        }
        else if (under >= TOO_LOW_DIFF)       
        	result = ScoreTier.TOO_LOW;
        else if (diff <= PERFECT_RANGE)  
        	result = ScoreTier.PERFECT;
        else if (diff <= GREAT_RANGE)    
        	result = ScoreTier.GREAT;
        else if (diff <= OKAY_RANGE)     
        	result = ScoreTier.OKAY;
        else                             
        	result = ScoreTier.BUSTED;

        return result;
    }

    // Points awarded for this day's accuracy.
    public int getPointsEarned() {
        if (result == null) 
        	return 0;
        return switch (result) {
            case PERFECT -> PERFECT_PTS;
            case GREAT -> GREAT_PTS;
            case OKAY -> OKAY_PTS;
            case TOO_LOW -> TOO_LOW_PTS;
            case BUSTED  -> BUSTED_PTS;
        };
    }

    // Streak bonus: 10 extra points per consecutive successful tracking day.
    public int getStreakBonus(int streak) {
        if (result == ScoreTier.BUSTED || result == null) 
        	return 0;
        return streak * 10;
    }

    // summary (method overloading)
    public String getSummary() {
        return String.format("Target: %d cal | Consumed: %d cal | Diff: %+d | Status: %s",
                calorieGoal, getTotalCalories(),
                getTotalCalories() - calorieGoal,
                result != null ? result.name() : "IN PROGRESS");
    }

    public String getSummary(int streak) {
        return getSummary() + " | Habit Streak: +" + getStreakBonus(streak);
    }
}
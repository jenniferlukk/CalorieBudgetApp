package Exceptions;

/**
 * Thrown when a logged food item pushes the user's daily total 
 * significantly over their personalized calorie goal.
 * Acts as a health-safety boundary for the tracker.
 */
public class ExceedsGoalException extends Exception {
	
	private static final long serialVersionUID = 1L;
	
    private final int total;
    private final int goal;
    private final int over;

    public ExceedsGoalException(int total, int goal, int over) {
        super(String.format("Warning: Adding this food item pushes you %d calories over your daily target of %d! (Total: %d cal)", over, goal, total));
        this.total = total;
        this.goal  = goal;
        this.over  = over;
    }

    public int getTotal() { 
    	return total; 
    }
    
    public int getGoal() {
    	return goal; 
    }
    
    public int getOver() {
    	return over; 
    }
}
package Model;

public class Meal extends FoodItem {

    private String mealTime; 

    public Meal(String name, int calories, double protein, double carbs, double fat, String mealTime) {
        super(name, calories, protein, carbs, fat);
        this.mealTime = mealTime;
    }

    public String getMealTime() {
    	return mealTime;
    }
    
    public void setMealTime(String mealTime) {
    	this.mealTime = mealTime;
    }

    @Override public String getFoodType() {
    	return "Meal";
    }

    @Override
    public String getEmoji() {
        return switch (mealTime) {
            case "Breakfast" -> "🍳";
            case "Lunch" -> "🍜";
            case "Dinner" -> "🥘";
            default -> "🍴";
        };
    }

    @Override
    public String getDisplayName() {
        return getEmoji() + getName() + "  (" + getCalories() + " cal)";
    }
}
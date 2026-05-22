package Model;

public class Snack extends FoodItem {

    private boolean healthy;

    public Snack(String name, int calories, double protein, double carbs, double fat, boolean healthy) {
        super(name, calories, protein, carbs, fat);
        this.healthy = healthy;
    }

    public boolean isHealthy() {
    	return healthy;
    }
    public void setHealthy(boolean h){
    	this.healthy = h;
    }

    @Override public String getFoodType() {
    	return "Snack";
    }
    @Override public String getEmoji() {
    	return healthy ? "🥕" : "🍫"; 
    }
    
    @Override
    public String getDisplayName() {
        return getEmoji() + " " + getName() + "  (" + getCalories() + " cal)";
    }
}

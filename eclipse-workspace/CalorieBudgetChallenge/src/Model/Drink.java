package Model;

public class Drink extends FoodItem {

    private int volumeMl;

    public Drink(String name, int calories, double protein, double carbs, double fat, int volumeMl) {
        super(name, calories, protein, carbs, fat);
        this.volumeMl = volumeMl;
    }

    public int  getVolumeMl() {
    	return volumeMl;
    }
    
    public void setVolumeMl(int v) {
    	this.volumeMl = v; 
    }

    @Override public String getFoodType() { 
    	return "Drink"; 
    }

    @Override
    public String getEmoji() {
        if (getCalories() == 0) 
        	return "💧";
        return "🧃";
    }

    @Override
    public String getDisplayName() {
        return getEmoji() + " " + getName() + "  (" + getCalories() + " cal, " + volumeMl + "ml)";
    }
}
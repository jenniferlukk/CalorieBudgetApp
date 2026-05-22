package Model;

public abstract class FoodItem {
	
    private String name;
    private int calories;
    private double protein;   // grams
    private double carbs;     // grams
    private double fat;       // grams

    // Constructors
    public FoodItem() {
        this("Unknown", 0, 0, 0, 0);
    }

    public FoodItem(String name, int calories, double protein, double carbs, double fat) {
        this.name     = name;
        this.calories = calories;
        this.protein  = protein;
        this.carbs    = carbs;
        this.fat      = fat;
    }

    // Getter & Setter (Encapsulation) 

    public String getName() { 
    	return name; 
    }
    public void setName(String name) {
    	this.name = name;
    }

    public int getCalories() {
    	return calories;
    }
    
    public void setCalories(int cal) {
    	this.calories = cal; 
    }

    public double getProtein() { 
    	return protein; 
    }
    
    public double getCarbs() {
    	return carbs;
    }
    
    public double getFat() {
    	return fat;
    }
    

    // Abstract method (Polymorphism)
    public abstract String getFoodType();
    public abstract String getEmoji();
    
    // Overloaded display methods
    public String getDisplayName() {
        return getEmoji() + " " + name + "  (" + calories + " cal)";
    }

    public String getDisplayName(boolean showMacros) {
        if (!showMacros) return getDisplayName();
        return String.format("%s %s  |  %d cal  |  P:%.0fg  C:%.0fg  F:%.0fg",
                getEmoji(), name, calories, protein, carbs, fat);
    }

    // CSV helper methods
    public String toCsv() {
        return String.join(",",
                getFoodType(), name,
                String.valueOf(calories),
                String.valueOf(protein),
                String.valueOf(carbs),
                String.valueOf(fat));
    }

    @Override
    public String toString() {
        return getDisplayName();
    }
}


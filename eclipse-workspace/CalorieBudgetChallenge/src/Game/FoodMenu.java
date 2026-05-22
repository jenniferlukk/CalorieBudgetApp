package Game;

import Model.*; 
import java.util.ArrayList;
import java.util.List;

/**
 * provides the database of available FoodItems for tracking.
 * Functions as a static repository of nutritional data.
 */

public class FoodMenu {

    // Returns the full database of available foods to log
    public static List<FoodItem> getMenu() {
        List<FoodItem> menu = new ArrayList<>();

        // Meals 
        menu.add(new Meal("Oatmeal with Berries", 350, 12, 58, 6,  "Breakfast"));
        menu.add(new Meal("Scrambled Eggs & Toast", 420, 22, 38, 18, "Breakfast"));
        menu.add(new Meal("Avocado Toast", 380, 10, 42, 20, "Breakfast"));
        menu.add(new Meal("Pancakes (3)", 520, 9,  78, 18, "Breakfast"));
        menu.add(new Meal("Grilled Chicken Salad", 390, 38, 18, 14, "Lunch"));
        menu.add(new Meal("Turkey Sandwich",  460, 30, 52, 12, "Lunch"));
        menu.add(new Meal("Caesar Salad", 320, 14, 22, 20, "Lunch"));
        menu.add(new Meal("Veggie Wrap", 410, 14, 58, 12, "Lunch"));
        menu.add(new Meal("Big Mac Combo", 920, 35, 98, 44, "Lunch"));
        menu.add(new Meal("Grilled Salmon & Rice", 540, 42, 48, 16, "Dinner"));
        menu.add(new Meal("Pasta Bolognese", 720, 32, 88, 22, "Dinner"));
        menu.add(new Meal("Chicken Stir Fry", 480, 36, 52, 14, "Dinner"));
        menu.add(new Meal("Beef Tacos (2)", 580, 28, 58, 22, "Dinner"));
        menu.add(new Meal("Veggie Pizza (2 slices)", 480, 18, 64, 16, "Dinner"));

        // Snacks 
        menu.add(new Snack("Apple", 80, 0, 21, 0, true));
        menu.add(new Snack("Greek Yogurt", 30, 17, 9, 0, true));
        menu.add(new Snack("Almonds (handful)", 160, 6, 6, 14, true));
        menu.add(new Snack("Carrot Sticks", 50, 1, 12, 0, true));
        menu.add(new Snack("Protein Bar", 200, 20, 22, 6, true));
        menu.add(new Snack("Chocolate Bar", 240, 3, 30, 13, false));
        menu.add(new Snack("Bag of Chips", 280, 3, 38, 14, false));
        menu.add(new Snack("Cookies (3)", 320, 3,  46, 14, false));
        menu.add(new Snack("Ice Cream (scoop)", 210, 3, 26, 11, false));
        menu.add(new Snack("Donut", 290, 4, 36, 14, false));

        // Drinks
        menu.add(new Drink("Water", 0, 0, 0, 0, 500));
        menu.add(new Drink("Black Coffee", 5, 0, 1, 0, 240));
        menu.add(new Drink("Latte", 190, 7, 18, 10, 360));
        menu.add(new Drink("Orange Juice", 110, 2, 26, 0, 240));
        menu.add(new Drink("Smoothie", 220, 4, 48, 2, 350));
        menu.add(new Drink("Pop", 140, 0, 39, 0, 355));
        menu.add(new Drink("Energy Drink", 160, 1, 40, 0, 473));
        menu.add(new Drink("Protein Shake", 250, 25, 20, 5, 400));

        return menu;
    }
}

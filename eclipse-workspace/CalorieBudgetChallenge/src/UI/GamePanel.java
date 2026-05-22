package UI;

import Exceptions.ExceedsGoalException;
import Game.FoodMenu;
import Game.Log;
import Model.FoodItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// Game panel with food menu and log
public class GamePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
	private CalorieBudgetApp app;
    private Log round;
    private List<FoodItem> menu;
    
    private JLabel lblGoal, lblEaten, lblRemaining, lblScore, lblStreak;
    private JProgressBar pbCalories;
    private DefaultTableModel eatenModel;
    private JList<String> menuList;
    private DefaultListModel<String> menuListModel;

    public GamePanel(CalorieBudgetApp app) {
        this.app = app;
        setLayout(new BorderLayout(8, 8));
        setBackground(AppTheme.DARK_BLUE);
        setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
    }

    // header panel that continues to update as user eats food
    private JPanel createHeaderPanel() {
        JPanel p = new JPanel(new GridLayout(1, 5, 12, 0));
        p.setBackground(AppTheme.DARK_BLUE);
        p.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        lblGoal = AppComponents.statCard("🎯 GOAL", "— cal", AppTheme.BLUE);
        lblEaten = AppComponents.statCard("🍽 EATEN", "0 cal", AppTheme.GREEN);
        lblRemaining = AppComponents.statCard("📊 REMAINING", "— cal", AppTheme.YELLOW);
        lblScore = AppComponents.statCard("⭐ SCORE", "0 pts", AppTheme.PURPLE);
        lblStreak = AppComponents.statCard("🔥 STREAK", "×0", AppTheme.RED);

        p.add(AppComponents.wrapStat("🎯 GOAL", lblGoal));
        p.add(AppComponents.wrapStat("🍽 EATEN", lblEaten));
        p.add(AppComponents.wrapStat("📊 REMAINING", lblRemaining));
        p.add(AppComponents.wrapStat("⭐ SCORE", lblScore));
        p.add(AppComponents.wrapStat("🔥 STREAK", lblStreak));
        return p;
    }

    private JPanel createCenterPanel() {
        JPanel p = AppComponents.darkPanel(new GridLayout(1, 2, 10, 0));

        // left panel: Menu
        JPanel left = AppComponents.cardPanel(new BorderLayout(0, 6));
        left.setBorder(AppComponents.titledBorder("Menu"));
        menuListModel = new DefaultListModel<>();
        menuList = new JList<>(menuListModel);
        menuList.setFont(AppTheme.FONT_BODY); 
        menuList.setBackground(AppTheme.COLOR_CARD); 
        menuList.setForeground(AppTheme.COLOR_TEXT);
        menuList.setSelectionBackground(AppTheme.BLUE); 
        menuList.setSelectionForeground(Color.WHITE); 
        menuList.setFixedCellHeight(36);
        left.add(new JScrollPane(menuList), BorderLayout.CENTER);

        JPanel btnRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        JButton btnEat  = AppComponents.gameButton("Eat Selected", AppTheme.GREEN);
        JButton btnUndo = AppComponents.gameButton("Undo Last", AppTheme.COLOR_MUTED);
        btnEat.addActionListener(e -> eatSelected()); 
        btnUndo.addActionListener(e -> undoLast());
        btnRow.add(btnEat); 
        btnRow.add(btnUndo);
        left.add(btnRow, BorderLayout.SOUTH);

        p.add(left);

        // right panel: Eaten Table
        JPanel right = AppComponents.cardPanel(new BorderLayout(0, 6));
        right.setBorder(AppComponents.titledBorder("Eaten Today  "));
        eatenModel = new DefaultTableModel(new String[]{"Food", "Type", "Calories", "Protein", "Carbs", "Fat"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { 
            	return false; 
            }
        };
        JTable eatTable = AppComponents.buildTable(eatenModel);
        eatTable.getColumnModel().getColumn(0).setPreferredWidth(180);
        right.add(new JScrollPane(eatTable), BorderLayout.CENTER);

        // progress bar that fills out as calorie intake increases (by %)
        UIManager.put("ProgressBar.selectionForeground", AppTheme.COLOR_TEXT);  
        UIManager.put("ProgressBar.selectionBackground", AppTheme.COLOR_TEXT);
        pbCalories = new JProgressBar(0, 100); 
        pbCalories.setStringPainted(true);
        pbCalories.setFont(AppTheme.FONT_SMALL); 
        pbCalories.setBackground(AppTheme.COLOR_CARD);
        right.add(pbCalories, BorderLayout.SOUTH);

        p.add(right);
        return p;
    }

    // bottom panel with navigation buttons
    private JPanel createBottomPanel() {
        JPanel btnRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton btnEnd = AppComponents.gameButton("End Day & Score", AppTheme.BLUE);
        JButton btnMenu = AppComponents.gameButton("Main Menu", AppTheme.COLOR_MUTED);
        
        btnEnd.addActionListener(e -> endRound());
        btnMenu.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Return to main menu? Current round progress will be lost.", "Quit", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) 
                app.showScreen("WELCOME");
        });
        btnRow.add(btnEnd); 
        btnRow.add(btnMenu);
        return btnRow;
    }

    // new round logic
    public void startNewRound() {
        round = new Log(app.getUser().getDailyCalorieGoal());
        menu = FoodMenu.getMenu();
        menuListModel.clear();
        
        for (FoodItem f : menu) menuListModel.addElement(f.getDisplayName());
        eatenModel.setRowCount(0);
        
        lblGoal.setText(round.getCalorieGoal() + " cal");
        lblScore.setText(app.getUser().getTotalScore() + " pts");
        lblStreak.setText("×" + app.getUser().getStreak());
        updateStats();
    }

    // eaten food item logic
    private void eatSelected() {
        int idx = menuList.getSelectedIndex();
        if (idx < 0) return;
        FoodItem food = menu.get(idx);

        // update calorie statistics based on new food item added
        try {
            round.eatFood(food);
            addEatenRow(food);
            updateStats();
        // throw exception if over caloric budget by 200 cals
        } catch (ExceedsGoalException ex) {
            addEatenRow(food); 
            updateStats();
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Over Budget!", JOptionPane.WARNING_MESSAGE);
        }
    }

    // remove latest added food item from food log
    private void undoLast() {
        FoodItem removed = round.undoLast();
        if (removed != null && eatenModel.getRowCount() > 0) {
            eatenModel.removeRow(eatenModel.getRowCount() - 1);
            updateStats();
        }
    }

    private void addEatenRow(FoodItem food) {
        eatenModel.addRow(new Object[]{ food.getName(), food.getFoodType(), food.getCalories(),
                String.format("%.0fg", food.getProtein()), String.format("%.0fg", food.getCarbs()), String.format("%.0fg", food.getFat()) });
    }

    // update stats for header and progress bar
    private void updateStats() {
        int eaten = round.getTotalCalories();
        int goal = round.getCalorieGoal();
        int rem = round.getCaloriesRemaining();

        lblEaten.setText(eaten + " cal");
        lblRemaining.setText(rem + " cal");
        lblRemaining.setForeground(rem < 0 ? AppTheme.RED : rem < 100 ? AppTheme.YELLOW : AppTheme.GREEN);
        
        int actualPct = (int) (((eaten / (double) goal) * 100));
        pbCalories.setValue(Math.min(actualPct, 100));
        pbCalories.setString(eaten + " / " + goal + " cal  (" + actualPct + "%)");
        pbCalories.setForeground(actualPct > 110 ? AppTheme.RED : actualPct >= 90 ? AppTheme.GREEN : AppTheme.BLUE);
    }

    // end round logic
    private void endRound() {
    	// determine score tier and increment streak if valid
        Log.ScoreTier tier = round.finalise();
        if (tier == Log.ScoreTier.BUSTED || tier == Log.ScoreTier.TOO_LOW) {
            app.getUser().resetStreak();
        } else {
            app.getUser().incrementStreak();
        }
        
        int points = round.getPointsEarned();
        int bonus = round.getStreakBonus(app.getUser().getStreak());
        int diff = round.getTotalCalories() - round.getCalorieGoal();
        
        // pass back to the controller to save
        app.finishGameAndShowResults(round.getCalorieGoal(), round.getTotalCalories(), diff, points, bonus);
    }
}

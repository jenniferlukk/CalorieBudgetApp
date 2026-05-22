package UI;

import javax.swing.*;
import java.awt.*;

// Displays 3 calorie goal options for user based on setup inputs
public class OptionsPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
	private CalorieBudgetApp app;
    private JButton btnOptSlow, btnOptMod, btnOptFast;
    private int calSlow, calMod, calFast;

    public OptionsPanel(CalorieBudgetApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        setBackground(AppTheme.DARK_BLUE);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 20, 15, 20);
        g.gridx = 0; 
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridy = 0; 
        add(AppComponents.centeredLabel("Choose Your Goal", AppTheme.FONT_TITLE, AppTheme.BLUE), g);
        
        g.gridy = 1; 
        add(AppComponents.centeredLabel("Select a daily calorie target to start.", AppTheme.FONT_BODY, AppTheme.COLOR_MUTED), g);

        btnOptSlow = AppComponents.gameButton("", AppTheme.BLUE);
        btnOptMod  = AppComponents.gameButton("", AppTheme.BLUE);
        btnOptFast = AppComponents.gameButton("", AppTheme.BLUE);

        btnOptSlow.addActionListener(e -> app.startGame(calSlow));
        btnOptMod.addActionListener(e -> app.startGame(calMod));
        btnOptFast.addActionListener(e -> app.startGame(calFast));

        g.gridy = 2; 
        add(btnOptSlow, g);
        
        g.gridy = 3; 
        add(btnOptMod, g);
        
        g.gridy = 4; 
        add(btnOptFast, g);

        g.gridy = 5; 
        JButton btnBack = AppComponents.gameButton("Back to Setup", AppTheme.COLOR_MUTED);
        btnBack.addActionListener(e -> app.showScreen("SETUP"));
        add(btnBack, g);
    }

    public void setGoals(int slow, int mod, int fast) {
        this.calSlow = slow; 
        this.calMod = mod; 
        this.calFast = fast;
        
        btnOptSlow.setText("Slow (0.5 lb/wk) - " + slow + " cal");
        btnOptMod.setText("Moderate (1 lb/wk) - " + mod + " cal");
        btnOptFast.setText("Fast (2 lb/wk) - " + fast + " cal");
    }
}
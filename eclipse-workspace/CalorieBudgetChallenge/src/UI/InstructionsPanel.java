package UI;

import javax.swing.*;
import java.awt.*;

// Instructions screen
public class InstructionsPanel extends JPanel {
    private static final long serialVersionUID = 1L;
	private CalorieBudgetApp app;

    public InstructionsPanel(CalorieBudgetApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        setBackground(AppTheme.DARK_BLUE);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 20, 15, 20);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;

        g.gridy = 0;
        add(AppComponents.centeredLabel("How to Play", AppTheme.FONT_TITLE, AppTheme.GREEN), g);

        // Instructions text box
        g.gridy = 1;
        JTextArea instructionsText = new JTextArea(
            "1. Enter your stats to calculate your daily calorie goal.\n" +
            "2. Choose a weight goal (Slow, Moderate, Fast) to set your target.\n" +
            "3. Add food items from the menu to your daily log.\n" +
            "4. Try to get as close to your daily calorie target as possible!\n\n" +
            "To increase streak +1, the user must finish the day within the range of PERFECT, GREAT, or OKAY accuracy rating.\n" +
            "10 bonus points are granted per streak day.\n\n" +
            "If the user's calorie tracking is too far off from their goal (TOO LOW or OVER LIMIT), the streak will reset to 0." 
        );
        
        instructionsText.setFont(AppTheme.FONT_BODY);
        instructionsText.setForeground(AppTheme.COLOR_TEXT);
        instructionsText.setBackground(AppTheme.COLOR_CARD);
        instructionsText.setEditable(false);
        instructionsText.setLineWrap(true);
        instructionsText.setWrapStyleWord(true);
        instructionsText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(AppTheme.BLUE, 1, true),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        instructionsText.setPreferredSize(new Dimension(500, 250));
        add(instructionsText, g);

        // Scoring legend
        g.gridy = 2;
        add(AppComponents.buildScoringLegend(), g);

        // Back Button
        g.gridy = 3;
        JPanel btnRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnBack = AppComponents.gameButton("Back to Menu", AppTheme.COLOR_MUTED);
        
        btnBack.addActionListener(e -> app.showScreen("WELCOME"));
        
        btnRow.add(btnBack);
        add(btnRow, g);
    }
}

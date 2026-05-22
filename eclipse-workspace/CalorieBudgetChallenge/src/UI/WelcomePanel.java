package UI;

import javax.swing.*;
import java.awt.*;

public class WelcomePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
	private CalorieBudgetApp app;
    private JTextField nameTF;

    public WelcomePanel(CalorieBudgetApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        setBackground(AppTheme.DARK_BLUE);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 20, 10, 20);
        g.gridx = 0; 
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridy = 0; 
        add(AppComponents.centeredLabel("Calorie Budget App", AppTheme.FONT_TITLE, AppTheme.GREEN), g);
        
        g.gridy = 1; 
        add(AppComponents.centeredLabel("Hit your daily calorie goal. Score points. Beat your streak.", AppTheme.FONT_BODY, AppTheme.COLOR_MUTED), g);
        
        // add scoring legend
        g.gridy = 2; 
        add(AppComponents.buildScoringLegend(), g);

        // add input field for username
        g.gridy = 3;
        JPanel nameRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        JLabel nameLabel = new JLabel("Your name:");
        nameLabel.setForeground(AppTheme.COLOR_TEXT); 
        nameLabel.setFont(AppTheme.FONT_BODY);
        
        nameTF = new JTextField("username", 14); // default text
        nameTF.setFont(AppTheme.FONT_BODY); 
        nameTF.setBackground(AppTheme.COLOR_CARD);
        nameTF.setForeground(AppTheme.COLOR_TEXT); 
        nameTF.setCaretColor(AppTheme.COLOR_TEXT);
        nameTF.setBorder(BorderFactory.createLineBorder(AppTheme.BLUE));
        
        nameRow.add(nameLabel); 
        nameRow.add(nameTF);
        add(nameRow, g);

        // add navigation buttons to other panels
        g.gridy = 4;
        JPanel btnRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        JButton btnPlay  = AppComponents.gameButton("Start", AppTheme.GREEN);
        JButton btnHelp  = AppComponents.gameButton("How to Play", AppTheme.BLUE);
        JButton btnBoard = AppComponents.gameButton("Leaderboard", AppTheme.PURPLE);

        btnPlay.addActionListener(e -> {
            String name = nameTF.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a username.", "Missing Name", JOptionPane.WARNING_MESSAGE);
                return;
            }
            app.loginUser(name);
        });
        
        btnHelp.addActionListener(e -> app.showScreen("INSTRUCTIONS"));
        btnBoard.addActionListener(e -> app.showLeaderboard());

        btnRow.add(btnPlay); 
        btnRow.add(btnHelp); 
        btnRow.add(btnBoard);
        add(btnRow, g);
    }
}
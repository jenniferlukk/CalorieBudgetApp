package UI;

import javax.swing.*;
import java.awt.*;

// Shows user a summary of daily results
public class ResultPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
	private CalorieBudgetApp app;
    private JLabel resultDetail, resultPoints;

    public ResultPanel(CalorieBudgetApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        setBackground(AppTheme.DARK_BLUE);

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; 
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(8, 40, 8, 40);

        resultDetail = new JLabel("", SwingConstants.CENTER); 
        resultDetail.setFont(AppTheme.FONT_H2);
        
        resultPoints = new JLabel("", SwingConstants.CENTER); 
        resultPoints.setFont(new Font("SansSerif", Font.BOLD, 22));

        g.gridy = 1; 
        add(resultDetail, g);
        
        g.gridy = 2; 
        add(resultPoints, g);
        
        // navigation buttons
        g.gridy = 3;
        JPanel btnRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        JButton btnNextRound = AppComponents.gameButton("Next Round", AppTheme.GREEN);
        JButton btnMainMenu  = AppComponents.gameButton("Main Menu", AppTheme.COLOR_MUTED);
        JButton btnBoard = AppComponents.gameButton("Leaderboard", AppTheme.PURPLE);

        // Button Logic
        btnNextRound.addActionListener(e -> app.startGame(app.getUser().getDailyCalorieGoal()));
        btnMainMenu.addActionListener(e -> app.showScreen("WELCOME"));
        btnBoard.addActionListener(e -> app.showLeaderboard());

        btnRow.add(btnNextRound); 
        btnRow.add(btnBoard); 
        btnRow.add(btnMainMenu);
        add(btnRow, g);
    }

    public void setResults(int goal, int eaten, int diff, int points, int bonus, int totalScore) {
        resultDetail.setText(String.format("Goal: %d cal | You ate: %d cal | Diff: %+d", goal, eaten, diff));
        resultDetail.setForeground(AppTheme.COLOR_TEXT);
        
        resultPoints.setText("+" + points + " pts" + " | Total: " + totalScore + "pts");
        resultPoints.setForeground(AppTheme.YELLOW);
    }
}

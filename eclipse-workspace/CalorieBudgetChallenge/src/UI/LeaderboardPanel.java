package UI;

import Model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// Leaderboard panel displaying table of data
public class LeaderboardPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
	private CalorieBudgetApp app;
    private DefaultTableModel lbModel;

    public LeaderboardPanel(CalorieBudgetApp app) {
        this.app = app;
        setLayout(new BorderLayout(0, 12));
        setBackground(AppTheme.DARK_BLUE);
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("Leaderboard", SwingConstants.CENTER);
        title.setFont(AppTheme.FONT_TITLE); 
        title.setForeground(AppTheme.YELLOW);
        add(title, BorderLayout.NORTH);

        // set table columns and header
        String[] cols = {"Rank", "User", "High Score", "Streak", "Rounds"};
        lbModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) {
                return false; 
            }
        };
        
        JTable tbl = AppComponents.buildTable(lbModel);
        tbl.getColumnModel().getColumn(0).setPreferredWidth(50);  // Rank
        tbl.getColumnModel().getColumn(1).setPreferredWidth(180); // User
        tbl.getColumnModel().getColumn(2).setPreferredWidth(80);  // High Score
        tbl.getColumnModel().getColumn(3).setPreferredWidth(60);  // Streak
        tbl.getColumnModel().getColumn(4).setPreferredWidth(60);  // Rounds

        add(new JScrollPane(tbl), BorderLayout.CENTER);

        // Back button logic
        JPanel btnRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnBack = AppComponents.gameButton("Back", AppTheme.COLOR_MUTED);
        
        btnBack.addActionListener(e -> app.showScreen("WELCOME"));
        
        btnRow.add(btnBack);
        add(btnRow, BorderLayout.SOUTH);
    }

    // Fetches the latest database entries from the main app and updates the table
    public void refreshLeaderboard() {
        lbModel.setRowCount(0);
        
        // load scoreboard entries
        List<User> entries = app.getScoreboard().getEntries();
        
        for (int i = 0; i < entries.size(); i++) {
            User usr = entries.get(i);
            lbModel.addRow(new Object[]{
                    (i == 0 ? "🥇 " : i == 1 ? "🥈 " : i == 2 ? "🥉 " : (i+1) + "."),
                    usr.getName(), 
                    usr.getHighScore(), 
                    usr.getStreak() + " 🔥", 
                    usr.getRoundsPlayed()
            });
        }
    }
}

package UI;

import Exceptions.ScoreFileException;
import Game.Scoreboard;
import Model.User;

import javax.swing.*;
import java.awt.*;

public class CalorieBudgetApp extends JFrame {

    private static final long serialVersionUID = 1L;
    
    // core data
    private User user;
    private final Scoreboard scoreBoard = new Scoreboard();
    
    // UI Navigation
    private CardLayout cards;
    private JPanel cardContainer;
    
    // Panel References
    private SetupPanel setupPanel;
    private OptionsPanel optionsPanel;
    private GamePanel gamePanel;
    private ResultPanel resultPanel;
    private LeaderboardPanel leaderboardPanel;

    public CalorieBudgetApp() {
        super("Calorie Budget App");
        try { scoreBoard.load(); 
        } catch (ScoreFileException ignored) {}
        
        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(AppTheme.DARK_BLUE);

        cards = new CardLayout();
        cardContainer = new JPanel(cards);
        
        // Initialize Panels
        WelcomePanel welcomePanel = new WelcomePanel(this);
        setupPanel = new SetupPanel(this);
        optionsPanel = new OptionsPanel(this);
        InstructionsPanel instructionsPanel = new InstructionsPanel(this);
        gamePanel = new GamePanel(this);
        resultPanel = new ResultPanel(this);
        leaderboardPanel = new LeaderboardPanel(this);

        // Add to CardLayout
        cardContainer.add(welcomePanel, "WELCOME");
        cardContainer.add(setupPanel, "SETUP");
        cardContainer.add(optionsPanel, "OPTIONS");
        cardContainer.add(instructionsPanel, "INSTRUCTIONS");
        cardContainer.add(gamePanel, "GAME");
        cardContainer.add(resultPanel, "RESULTS");
        cardContainer.add(leaderboardPanel, "LEADERBOARD");

        add(cardContainer);
        showScreen("WELCOME");
    }

    // Routing Methods

    public void showScreen(String screenName) {
        cards.show(cardContainer, screenName);
    }

    public void loginUser(String name) {
        if (user == null || !user.getName().equalsIgnoreCase(name)) {
            boolean found = false;
            for (User savedUser : scoreBoard.getEntries()) {
                if (savedUser.getName().equalsIgnoreCase(name)) {
                    user = savedUser;
                    found = true;
                    break;
                }
            }
            if (!found) 
            	user = new User(name);
        }
        setupPanel.loadUserData(); 
        showScreen("SETUP");
    }

    public void goToOptions(int slow, int mod, int fast) {
        optionsPanel.setGoals(slow, mod, fast);
        showScreen("OPTIONS");
    }

    public void startGame(int targetCalories) {
        user.setDailyCalorieGoal(targetCalories);
        gamePanel.startNewRound();
        showScreen("GAME");
    }

    public void finishGameAndShowResults(int goal, int eaten, int diff, int points, int bonus) {
        // Save to scoreboard
        user.addScore(points + bonus);
        user.incrementRounds();
        scoreBoard.submit(user);
        try { scoreBoard.save(); 
        } catch (ScoreFileException ignored) {}

        // Tell result panel to update its text
        resultPanel.setResults(goal, eaten, diff, points, bonus, user.getTotalScore());
        showScreen("RESULTS");
    }

    public void showLeaderboard() {
        leaderboardPanel.refreshLeaderboard();
        showScreen("LEADERBOARD");
    }

    // Getters for Panels
    public User getUser() { 
    	return user; 
    }
    
    public Scoreboard getScoreboard() { 
    	return scoreBoard; 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
            } catch (Exception ignored) {}
            
            new CalorieBudgetApp().setVisible(true);
        });
    }
}
package UI;

import Model.User;
import javax.swing.*;
import java.awt.*;

// Setup Panel for users to input personal data
public class SetupPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
	private CalorieBudgetApp app;
    private JTextField AgeTF, HeightTF, CWeightTF;
    private JComboBox<String> GenderCB, ActivityCB, GoalCB;

    public SetupPanel(CalorieBudgetApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        setBackground(AppTheme.DARK_BLUE);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 20, 10, 20);
        g.gridx = 0; 
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridy = 0; 
        add(AppComponents.centeredLabel("Set Your Goals", AppTheme.FONT_TITLE, AppTheme.BLUE), g);
        
        g.gridy = 1; 
        add(AppComponents.centeredLabel("Enter your stats to calculate your TDEE.", AppTheme.FONT_BODY, AppTheme.COLOR_MUTED), g);

        JPanel form = AppComponents.darkPanel(new GridLayout(6, 2, 10, 15));
        form.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
        // user data
        AgeTF = createTextField(); 
        HeightTF = createTextField(); 
        CWeightTF = createTextField();
        GenderCB = new JComboBox<>(new String[]{"Male", "Female"});
        ActivityCB = new JComboBox<>(new String[]{ "Sedentary", "Lightly Active", "Moderately Active", "Active", "Very Active"});
        GoalCB = new JComboBox<>(new String[]{"Lose Weight", "Maintain Weight", "Gain Weight"});

        addFormRow(form, "Age (years):", AgeTF);
        addFormRow(form, "Height (cm):", HeightTF);
        addFormRow(form, "Current Weight (kg):", CWeightTF);
        addFormRow(form, "Gender:", GenderCB);
        addFormRow(form, "Activity Level:", ActivityCB);
        addFormRow(form, "Your Goal:", GoalCB);

        g.gridy = 2; 
        add(form, g);

        // calculation and menu button
        g.gridy = 3;
        JPanel btnRow = AppComponents.darkPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnCalc = AppComponents.gameButton("Calculate Options", AppTheme.GREEN);
        JButton btnBack = AppComponents.gameButton("Back to Menu", AppTheme.COLOR_MUTED);

        btnCalc.addActionListener(e -> calculateAndProceed());
        btnBack.addActionListener(e -> app.showScreen("WELCOME"));

        btnRow.add(btnCalc); 
        btnRow.add(btnBack);
        add(btnRow, g);
    }

    // TDEE calculation method
    private void calculateAndProceed() {
        try {
            int age = Integer.parseInt(AgeTF.getText().trim());
            double height = Double.parseDouble(HeightTF.getText().trim());
            double weight = Double.parseDouble(CWeightTF.getText().trim());
            
            // Save data to User
            User user = app.getUser();
            user.setAge(age); 
            user.setHeight(height); 
            user.setWeight(weight);
            user.setGender((String) GenderCB.getSelectedItem());
            user.setActivityLevel((String) ActivityCB.getSelectedItem());
            user.setGoalType((String) GoalCB.getSelectedItem());

            // multipliers from Mifflin-St Jeor equation
            double actMult = new double[]{1.2, 1.375, 1.55, 1.725, 1.9}[ActivityCB.getSelectedIndex()];
            boolean isMale = GenderCB.getSelectedIndex() == 0;
            String goalType = (String) GoalCB.getSelectedItem();

            double bmr = isMale ? (10 * weight) + (6.25 * height) - (5 * age) + 5 : (10 * weight) + (6.25 * height) - (5 * age) - 161;
            int tdee = (int) Math.round(bmr * actMult);

            if (goalType.equals("Maintain Weight")) {
                app.startGame(tdee);
                return;
            }

            int mod = goalType.equals("Lose Weight") ? -1 : 1;
            int calSlow = Math.max(1200, tdee + (250 * mod));
            int calMod  = Math.max(1200, tdee + (500 * mod));
            int calFast = Math.max(1200, tdee + (1000 * mod));

            app.goToOptions(calSlow, calMod, calFast);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // check if user is existing in data file to populate fields
    public void loadUserData() {
        User u = app.getUser();
        if (u.getAge() > 0) {
            AgeTF.setText(String.valueOf(u.getAge()));
            HeightTF.setText(String.valueOf(u.getHeight()));
            CWeightTF.setText(String.valueOf(u.getWeight()));
            GenderCB.setSelectedItem(u.getGender());
            ActivityCB.setSelectedItem(u.getActivityLevel());
            GoalCB.setSelectedItem(u.getGoalType());
        } else {
            AgeTF.setText(""); 
            HeightTF.setText(""); 
            CWeightTF.setText("");
            GenderCB.setSelectedIndex(0); 
            ActivityCB.setSelectedIndex(0); 
            GoalCB.setSelectedIndex(0);
        }
    }

    // Quick helpers to keep constructor clean
    private JTextField createTextField() {
        JTextField tf = new JTextField("");
        tf.setBackground(AppTheme.COLOR_CARD); 
        tf.setForeground(AppTheme.COLOR_TEXT); 
        tf.setCaretColor(AppTheme.COLOR_TEXT); 
        tf.setFont(AppTheme.FONT_BODY);
        return tf;
    }
    
    private void addFormRow(JPanel p, String label, JComponent field) {
        JLabel l = new JLabel(label); 
        l.setForeground(AppTheme.COLOR_TEXT); 
        l.setFont(AppTheme.FONT_BODY);
        p.add(l); 
        p.add(field);
    }
}
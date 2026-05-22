package UI;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class AppComponents {

	// clickable button
    public static JButton gameButton(String text, Color bg) {
        JButton b = new JButton(text);
        
        b.setFont(AppTheme.FONT_BODY); 
        b.setBackground(bg);
        b.setForeground(Color.WHITE); 
        b.setFocusPainted(false);
        b.setBorderPainted(false); 
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        
        return b;
    }

    // sets consistent background for app
    public static JPanel darkPanel(LayoutManager lm) {
        JPanel p = new JPanel(lm);
        p.setBackground(AppTheme.DARK_BLUE);
        return p;
    }

    // card panel component
    public static JPanel cardPanel(LayoutManager lm) {
        JPanel p = new JPanel(lm);
        p.setBackground(AppTheme.COLOR_CARD);
        p.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        return p;
    }

    // creates centered text
    public static JLabel centeredLabel(String text, Font font, Color color) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        
        l.setFont(font); 
        l.setForeground(color);
        
        return l;
    }

    // creates border with title
    public static Border titledBorder(String title) {
        TitledBorder tb = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(AppTheme.BLUE, 1), title,
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 13), AppTheme.BLUE);
        
        return BorderFactory.createCompoundBorder(tb,
                BorderFactory.createEmptyBorder(4, 4, 4, 4));
    }

    // creates table
    public static JTable buildTable(DefaultTableModel model) {
        JTable t = new JTable(model);
        
        t.setFont(AppTheme.FONT_BODY); 
        t.setRowHeight(28);
        t.setBackground(new Color(230, 230, 235));  
        t.setForeground(Color.BLACK);              
        t.setGridColor(new Color(200, 200, 200));  
        
        JTableHeader h = t.getTableHeader();
        
        h.setFont(AppTheme.FONT_BODY);
        h.setBackground(new Color(173, 216, 230)); 
        h.setForeground(Color.BLACK);       
        
        return t;
    }

    // creates stat card for game panel header
    public static JLabel statCard(String label, String value, Color col) {
        JLabel l = new JLabel(value, SwingConstants.CENTER);
        
        l.setFont(AppTheme.FONT_MONO); 
        l.setForeground(col);
        
        return l;
    }

    public static JPanel wrapStat(String label, JLabel valueLabel) {
        JPanel p = cardPanel(new BorderLayout(0, 2));
        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        
        lbl.setFont(AppTheme.FONT_SMALL); 
        lbl.setForeground(AppTheme.COLOR_MUTED);
        
        p.add(lbl, BorderLayout.NORTH);
        p.add(valueLabel, BorderLayout.CENTER);
        
        return p;
    }

    // creates legend to display scoring system
    public static JPanel buildScoringLegend() {
        JPanel p = new JPanel(new GridLayout(5, 1, 0, 4)); 
        
        p.setBackground(AppTheme.COLOR_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.YELLOW, 1, true), 
                BorderFactory.createEmptyBorder(10, 20, 10, 20))); 
        
        addLegendRow(p, "± 50 cal of target", "PERFECT — 100 pts", AppTheme.GREEN);
        addLegendRow(p, "± 100 cal", "GREAT — 75 pts", AppTheme.BLUE);
        addLegendRow(p, "± 200 cal", "OKAY — 50 pts", AppTheme.YELLOW);
        addLegendRow(p, "Under target by 300+", "TOO LOW — 25 pts", AppTheme.COLOR_MUTED);
        addLegendRow(p, "Over target by 200+", "OVER LIMIT — 0 pts", AppTheme.RED);
        
        return p;
    }
    
    // method to add scoring tier as a row
    private static void addLegendRow(JPanel p, String left, String right, Color col) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(AppTheme.COLOR_CARD);
        
        JLabel l = new JLabel(left);
        l.setForeground(AppTheme.COLOR_TEXT);
        l.setFont(AppTheme.FONT_SMALL);
        
        JLabel r = new JLabel(right);
        r.setForeground(col);    
        r.setFont(new Font("SansSerif", Font.BOLD, 12));
        
        row.add(l, BorderLayout.WEST); 
        row.add(r, BorderLayout.EAST);
        
        p.add(row);
    }
}

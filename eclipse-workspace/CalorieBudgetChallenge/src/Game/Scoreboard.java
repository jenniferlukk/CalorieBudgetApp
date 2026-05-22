package Game;

import Exceptions.ScoreFileException;
import Model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * saves tracking streaks to file.
 */

public class Scoreboard {

    private static final String FILE = "data/scoreboard.csv";
    private static final int MAX_ENTRIES = 10;

    private final List<User> entries = new ArrayList<>();
    
    // load & save 
    public void load() throws ScoreFileException {
        entries.clear();
        File f = new File(FILE);
        if (!f.exists()) 
        	return;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) 
                	entries.add(User.fromCsv(line));
            }
            
        } catch (IOException e) {
            throw new ScoreFileException("Failed to load tracking history: " + e.getMessage());
        }
        entries.sort(Comparator.comparingInt(User::getHighScore).reversed());
    }

    public void save() throws ScoreFileException {
        new File("data").mkdirs();
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (User p : entries) {
                bw.write(p.toCsv());
                bw.newLine();
            }
            
        } catch (IOException e) {
            throw new ScoreFileException("Failed to save tracking history: " + e.getMessage());
        }
    }

    // adds or updates a user profile entry
    public void submit(User updatedUser) {
        // searches up users entry in the list
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i).getName().equalsIgnoreCase(updatedUser.getName())) {
                entries.remove(i);
                break; 
            }
        }
        
        // update user entry
        entries.add(updatedUser);
        
        // sort list highest to lowest score
        entries.sort(Comparator.comparingInt(User::getHighScore).reversed());
        
        if (entries.size() > MAX_ENTRIES) {
            entries.subList(MAX_ENTRIES, entries.size()).clear();
        }
    }

    public List<User> getEntries() { 
    	return new ArrayList<>(entries); 
    }

    /** Overloaded: get top N entries. */
    public List<User> getEntries(int limit) {
        return entries.subList(0, Math.min(limit, entries.size()));
    }
}
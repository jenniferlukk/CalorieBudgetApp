package Exceptions;

/**
 * Thrown when the application cannot read from or write to 
 * the user's tracking history CSV file (data/scoreboard.csv).
 */
public class ScoreFileException extends Exception {
	
	private static final long serialVersionUID = 1L;
	
    public ScoreFileException(String message) {
        super(message); 
    }
}
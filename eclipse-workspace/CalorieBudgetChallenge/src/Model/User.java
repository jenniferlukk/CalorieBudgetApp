package Model;

public class User {

  private String name;
  private int totalScore;
  private int streak;
  private int roundsPlayed;
  private int highScore;
  private int dailyCalorieGoal = 2000; // Default
  private int age;
  private double height;
  private double weight;
  private String gender;
  private String activityLevel;
  private String goalType;
  

  // constructors

  public User() {
    this("Player");
  }

  public User(String name) {
    this.name = name;
    this.totalScore  = 0;
    this.streak = 0;
    this.roundsPlayed = 0;
    this.highScore = 0;
  }

  // Getters & Setters
  public String getName() {
  	return name;
  }
  
  public void setName(String name) {
  	this.name = name; 
  }
  
  public int getAge() {
	    return age;
	}

	public void setAge(int age) {
	    this.age = age;
	}

	public double getHeight() {
	    return height;
	}

	public void setHeight(double height) {
	    this.height = height;
	}

	public double getWeight() {
	    return weight;
	}

	public void setWeight(double weight) {
	    this.weight = weight;
	}

	public String getGender() {
	    return gender;
	}

	public void setGender(String gender) {
	    this.gender = gender;
	}

	public String getActivityLevel() {
	    return activityLevel;
	}

	public void setActivityLevel(String activityLevel) {
	    this.activityLevel = activityLevel;
	}

	public String getGoalType() {
	    return goalType;
	}

	public void setGoalType(String goalType) {
	    this.goalType = goalType;
	}
	
  public int getTotalScore() {
	  return totalScore; 
  }
  
  public int getStreak() {
	  return streak; 
  }
  
  public int getRoundsPlayed() {
	  return roundsPlayed; 
  }
  
  public int getHighScore() {
	  return highScore; 
  }
  
  public int getDailyCalorieGoal() {
      return dailyCalorieGoal;
  }

  public void setDailyCalorieGoal(int calories) {
      this.dailyCalorieGoal = calories;
  }
  
  // Game methods
  public void addScore(int points) {
    totalScore += points;
    if (totalScore > highScore) 
    	highScore = totalScore;
  }

  public void incrementStreak() {
	  streak++; 
  }
  
  public void resetStreak() {
	  streak = 0;
  }
  
  public void incrementRounds() {
	  roundsPlayed++;
  }

  // CSV helpers

  public String toCsv() {
	  return name + "," +
		       totalScore + "," +
		       streak + "," +
		       roundsPlayed + "," +
		       highScore + "," +
		       age + "," +
		       height + "," +
		       weight + "," +
		       gender + "," +
		       activityLevel + "," +
		       goalType;
  }

  public static User fromCsv(String line) {
    String[] p = line.split(",");
    User usr = new User(p[0]);

    usr.totalScore = Integer.parseInt(p[1]);
    usr.streak = Integer.parseInt(p[2]);
    usr.roundsPlayed = Integer.parseInt(p[3]);
    usr.highScore = Integer.parseInt(p[4]);

    usr.age = Integer.parseInt(p[5]);
    usr.height = Double.parseDouble(p[6]);
    usr.weight = Double.parseDouble(p[7]);
    usr.gender = p[8];
    usr.activityLevel = p[9];
    usr.goalType = p[10];
    return usr;
  }

  @Override
  public String toString() {
    return String.format("Player: %s | Score: %d | Streak: %d | Best: %d",
        name, totalScore, streak, highScore);
  }
}

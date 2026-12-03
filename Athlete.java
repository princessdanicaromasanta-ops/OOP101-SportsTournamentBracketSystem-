public class Athlete {
    private String name;
    private int number;
    private int wins;
    private int losses;
    private int points;
    private int score; 

    public Athlete(String name, int number) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getPoints() {
        return points;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void addWin() {
        wins++;
    }

    public void addLoss() {
        losses++;
    }

    public void addPoints(int p) {
        points += p;
    }

    @Override
    public String toString() {
        return name;
    }

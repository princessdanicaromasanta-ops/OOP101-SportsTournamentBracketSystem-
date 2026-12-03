import java.util.ArrayList;

public class Team {
    private String name;
    private ArrayList<Athlete> members = new ArrayList<>();
    private int wins;
    private int losses;
    private int totalPoints;

    public Team(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void addMember(Athlete a) {
        members.add(a);
    }

    public void removeMember(Athlete a) {
        members.remove(a);
    }

    public ArrayList<Athlete> getMembers() {
        return members;
    }

    public void addWin() {
        wins++;
    }

    public void addLoss() {
        losses++;
    }

    public void addPoints(int p) {
        totalPoints += p;
    }

    @Override
    public String toString() {
        return name;
    }
}

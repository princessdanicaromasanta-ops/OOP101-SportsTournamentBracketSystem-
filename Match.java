public class Match {
    private Object player1;
    private Object player2;
    private int score1;
    private int score2;
    private Object winners; 
    private Sport sport;
    private boolean isCompleted;

    public Match(Object player1, Object player2, Sport sport) {
        this.player1 = player1;
        this.player2 = player2;
        this.sport = sport;
        if (player2 == null) { 
            winners = player1;
            isCompleted = true;
        }
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public boolean isBye() {
        return player2 == null;
    }

    public Object getWinner() {
        return winners;
    }

    public void setResult(int s1, int s2) {
        if (isCompleted) {
            throw new IllegalStateException("This match is already completed.");
        }
        if (s1 < 0 || s2 < 0) {
            throw new IllegalArgumentException("Scores cannot be negative.");
        }

        int side = sport.determineWinner(s1, s2); 

        score1 = s1;
        score2 = s2;
        addPointsTo(player1, s1);
        addPointsTo(player2, s2);

        Object loser;
        if (side == 1) {
            winners = player1;
            loser = player2;
        } else {
            winners = player2;
            loser = player1;
        }
        addWinTo(winners);
        addLossTo(loser);
        isCompleted = true;
    }

    public static String nameOf(Object p) {
        if (p instanceof Athlete) {
            return ((Athlete) p).getName();
        }
        return ((Team) p).getName();
    }

    public static int winsOf(Object p) {
        if (p instanceof Athlete) {
            return ((Athlete) p).getWins();
        }
        return ((Team) p).getWins();
    }

    public static int lossesOf(Object p) {
        if (p instanceof Athlete) {
            return ((Athlete) p).getLosses();
        }
        return ((Team) p).getLosses();
    }

    public static int pointsOf(Object p) {
        if (p instanceof Athlete) {
            return ((Athlete) p).getPoints();
        }
        return ((Team) p).getTotalPoints();
    }

    private static void addWinTo(Object p) {
        if (p instanceof Athlete) {
            ((Athlete) p).addWin();
        } else {
            ((Team) p).addWin();
        }
    }

    private static void addLossTo(Object p) {
        if (p instanceof Athlete) {
            ((Athlete) p).addLoss();
        } else {
            ((Team) p).addLoss();
        }
    }

    private static void addPointsTo(Object p, int pts) {
        if (p instanceof Athlete) {
            ((Athlete) p).setScore(pts);
            ((Athlete) p).addPoints(pts);
        } else {
            ((Team) p).addPoints(pts);
        }
    }

    @Override
    public String toString() {
        if (isBye()) {
            return nameOf(player1) + " (BYE - advances automatically)";
        }
        if (!isCompleted) {
            return nameOf(player1) + " vs " + nameOf(player2) + "  [Pending]";
        }
        return nameOf(player1) + " vs " + nameOf(player2) + "  " + sport.formatScore(score1, score2)
                + "  Winner: " + nameOf(winners);
    }
}

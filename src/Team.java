public class Team {
    private String teamName;
    private int score;

    // Constructor, getters, and setters would be here...

    public Team(String name, int score) {
        this.teamName = name;
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public String getTeamName() {
        return teamName;
    }
}

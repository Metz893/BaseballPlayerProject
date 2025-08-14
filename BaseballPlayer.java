public class BaseballPlayer implements Comparable<BaseballPlayer>{
    private String name;
    private String team;
    private double battingAverage;

    // Constructor
    BaseballPlayer(String name, String team, double avg) {
        this.name = name;
        this.team = team;
        this.battingAverage = avg;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for team
    public String getTeam() {
        return team;
    }

    // Setter for team
    public void setTeam(String team) {
        this.team = team;
    }

    // Getter for battingAverage
    public double getBattingAverage() {
        return battingAverage;
    }

    // Setter for battingAverage
    public void setBattingAverage(double battingAverage) {
        this.battingAverage = battingAverage;
    }

    public String toString() {
        return getName() + " " + "(" + getTeam() + "), " + getBattingAverage();
    }

    public int compareTo(BaseballPlayer other) {
        if (this.getName().equals(other.getName()) && 
            this.getTeam().equals(other.getTeam())) {
                return 0;
        }
        return (int) ((this.getBattingAverage() - other.getBattingAverage()) * 1000);
    }
}

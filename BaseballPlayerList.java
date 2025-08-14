import java.util.List;
import java.util.ArrayList;

public class BaseballPlayerList {
	List<BaseballPlayer> players;

	public BaseballPlayerList () {
		players = new ArrayList<>();
	}

	public void add (String name, String team, double avg) {
		players.add(new BaseballPlayer(name, team, avg));
	}

	public BaseballPlayer getHighestAvg(String team) {
		ArrayList<BaseballPlayer> playerTeam = new ArrayList<>();

        playerTeam = getPlayersOnTeam(team);

		if (playerTeam.size() == 0) {
			return null;
		}

        double best = playerTeam.get(0).getBattingAverage(); 
        BaseballPlayer bestPlayer = playerTeam.get(0);

        for (BaseballPlayer  b : playerTeam) {
            if (b.getBattingAverage() > best) {
                best = b.getBattingAverage();
                bestPlayer = b;
            }
        } 
        return bestPlayer;
    }

    private ArrayList<BaseballPlayer> getPlayersOnTeam(String team) {

    	ArrayList<BaseballPlayer> playersOnTeam = new ArrayList<>();

    	for (BaseballPlayer b : players) {
            if (b.getTeam().equals(team)) {
            	playersOnTeam.add(b);
            }
        } 

        return playersOnTeam;
    }

}
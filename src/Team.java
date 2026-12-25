public class Team {
    private final String teamName;
    private final FootballPlayer[] players;
    private int size;

    public Team(String teamName, int capacity) {
        if (teamName == null || teamName.isBlank()) {
            throw new IllegalArgumentException("Team name must not be null or blank");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.teamName = teamName;
        this.players = new FootballPlayer[capacity];
        this.size = 0;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return players.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == players.length;
    }

    public boolean addPlayer(FootballPlayer player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        if (isFull()) {
            return false;
        }
        if (findPlayerById(player.getId()) != null) {
            return false;
        }
        players[size] = player;
        size++;
        return true;
    }

    public FootballPlayer findPlayerById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }

    public boolean removePlayerById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public double averageMarketValue() {
        if (isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += players[i].getMarketValue();
        }
        return total / size;
    }

    public int countInjuredPlayers() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (players[i].isInjured()) {
                count++;
            }
        }
        return count;
    }

    public FootballPlayer[] findPlayersByGoals(int minGoals) {
        if (minGoals < 0) {
            throw new IllegalArgumentException("Goals cannot be negative");
        }
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (players[i].getGoals() >= minGoals) {
                count++;
            }
        }
        FootballPlayer[] result = new FootballPlayer[count];
        int index = 0;
        for (int i = 0; i < size; i++) {
            if (players[i].getGoals() >= minGoals) {
                result[index] = players[i];
                index++;
            }
        }
        return result;
    }

    public void printAllPlayers() {
        if (isEmpty()) {
            System.out.println("Team has no players");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(players[i]);
        }
    }
}

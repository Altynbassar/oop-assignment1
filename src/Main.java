public class Main {
    public static void main(String[] args) {

        Team team = new Team("Real Madrid", 4);

        FootballPlayer p1 = new FootballPlayer("Ronaldo", 30, 20, 100000000);
        FootballPlayer p2 = new FootballPlayer("Messi", 28, 15, 90000000);
        FootballPlayer p3 = new FootballPlayer("Mbappe", 25, 10, 120000000);

        System.out.println("=== ADD PLAYERS ===");

        System.out.println(team.addPlayer(p1));
        System.out.println(team.addPlayer(p2));
        System.out.println(team.addPlayer(p3));

        System.out.println("\n=== ALL PLAYERS ===");
        team.printAllPlayers();

        System.out.println("\n=== PLAYER METHODS ===");

        System.out.println("Surname: " + p1.getSurname() + ", age: " + p1.getAge()
                + ", goals: " + p1.getGoals()
                + ", market value: " + String.format("%.2f", p1.getMarketValue()));

        p1.setAge(31);
        p2.setMarketValue(95000000);
        System.out.println("After setters: " + p1.getAge() + ", " + String.format("%.2f", p2.getMarketValue()));

        p1.scoreGoal();
        p2.increaseMarketValue(10);
        p3.injure();

        System.out.println("Ronaldo scored a goal: " + p1);
        System.out.println("Messi increased market value: " + p2);
        System.out.println("Mbappe injured: " + p3.isInjured());

        System.out.println("Injured Mbappe can score: " + p3.scoreGoal());

        p3.recover();
        System.out.println("Mbappe recovered: " + !p3.isInjured());

        System.out.println("\n=== SEARCH ===");

        FootballPlayer found = team.findPlayerById(p1.getId());

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Player not found");
        }

        System.out.println("\n=== STATISTICS ===");

        System.out.println("Team name: " + team.getTeamName());
        System.out.println("Number of players: " + team.getSize());
        System.out.println("Team capacity: " + team.getCapacity());

        System.out.println("Average market value: "
                + String.format("%.2f", team.averageMarketValue()));

        System.out.println("Injured players: "
                + team.countInjuredPlayers());

        System.out.println("\n=== PLAYERS WITH AT LEAST 15 GOALS ===");

        FootballPlayer[] topScorers = team.findPlayersByGoals(15);

        for (int i = 0; i < topScorers.length; i++) {
            System.out.println(topScorers[i]);
        }

        System.out.println("\n=== REMOVE PLAYER ===");

        System.out.println("Removed: "
                + team.removePlayerById(p2.getId()));

        team.printAllPlayers();

        System.out.println("\n=== TEAM STATUS ===");

        System.out.println("Is empty: " + team.isEmpty());
        System.out.println("Is full: " + team.isFull());

        FootballPlayer p4 = new FootballPlayer("Benzema", 35);
        FootballPlayer p5 = new FootballPlayer("Neymar", 32);

        System.out.println("Add Benzema: " + team.addPlayer(p4));
        System.out.println("Add Neymar: " + team.addPlayer(p5));

        System.out.println("\n=== VALIDATION ===");

        try {
            new FootballPlayer("Invalid", 15);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            p1.setAge(60);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            p1.increaseMarketValue(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("\n=== FULL AND EMPTY TEAM ===");

        FootballPlayer p6 = new FootballPlayer("Modric", 40);
        System.out.println("Add to a full team: " + team.addPlayer(p6));

        Team emptyTeam = new Team("Reserve", 2);
        System.out.println("Is empty: " + emptyTeam.isEmpty());
        System.out.println("Average market value: " + emptyTeam.averageMarketValue());
        System.out.println("Remove from empty team: " + emptyTeam.removePlayerById(p1.getId()));
        emptyTeam.printAllPlayers();
    }
}

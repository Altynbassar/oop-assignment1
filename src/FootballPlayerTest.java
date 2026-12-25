public class FootballPlayerTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        FootballPlayer p1 = new FootballPlayer("Ronaldo", 30, 20, 1000000);
        check("Player surname is saved", p1.getSurname().equals("Ronaldo"));
        check("Player age is saved", p1.getAge() == 30);
        check("Healthy player scores", p1.scoreGoal() && p1.getGoals() == 21);
        p1.injure();
        check("Injured player cannot score", !p1.scoreGoal() && p1.getGoals() == 21);


        FootballPlayer p2 = new FootballPlayer("Young", 16);
        check("Minimum age 16 is accepted", p2.getAge() == 16);
        FootballPlayer p3 = new FootballPlayer("Veteran", 50);
        check("Maximum age 50 is accepted", p3.getAge() == 50);
        check("Zero goals and market value are accepted",
                p3.getGoals() == 0 && p3.getMarketValue() == 0.0);

        Team team = new Team("Test Team", 1);
        check("Empty team has average 0", team.averageMarketValue() == 0.0);
        check("Player can be added to team", team.addPlayer(p1));
        check("Full team rejects another player", !team.addPlayer(p2));
        check("Player can be removed", team.removePlayerById(p1.getId()));
        check("Team becomes empty after removal", team.isEmpty());


        try {
            new FootballPlayer("Invalid", 15);
            check("Age 15 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Age 15 is rejected", true);
        }

        try {
            new FootballPlayer("Invalid", 51);
            check("Age 51 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Age 51 is rejected", true);
        }

        try {
            new FootballPlayer("Invalid", 20, -1, 1000);
            check("Negative goals are rejected", false);
        } catch (IllegalArgumentException e) {
            check("Negative goals are rejected", true);
        }

        try {
            new FootballPlayer("Invalid", 20, 0, -100);
            check("Negative market value is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Negative market value is rejected", true);
        }

        try {
            new FootballPlayer("   ", 20);
            check("Blank surname is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Blank surname is rejected", true);
        }

        FootballPlayer next = new FootballPlayer("Next", 20);
        check("Rejected players do not use up IDs", next.getId() == p3.getId() + 1);

        System.out.println("\n=== TEST SUMMARY ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
}

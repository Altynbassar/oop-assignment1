public class FootballPlayer {
    private static final int MIN_AGE = 16;
    private static final int MAX_AGE = 50;
    private static int nextId = 1;

    private final int id;
    private final String surname;
    private int age;
    private int goals;
    private double marketValue;
    private boolean injured;

    public FootballPlayer(String surname, int age, int goals, double marketValue) {
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Player surname must not be null or blank");
        }
        if (goals < 0) {
            throw new IllegalArgumentException("Goals must not be negative");
        }
        this.surname = surname;
        this.goals = goals;
        setAge(age);
        setMarketValue(marketValue);
        this.injured = false;
        this.id = nextId++;
    }

    public FootballPlayer(String surname, int age) {
        this(surname, age, 0, 0.0);
    }

    public int getId() {
        return id;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public int getGoals() {
        return goals;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public boolean isInjured() {
        return injured;
    }

    public void setAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException("Age must be between " + MIN_AGE + " and " + MAX_AGE);
        }
        this.age = age;
    }

    public void setMarketValue(double marketValue) {
        if (!Double.isFinite(marketValue) || marketValue < 0) {
            throw new IllegalArgumentException("Market value must be a not negative number");
        }
        this.marketValue = marketValue;
    }

    public boolean scoreGoal() {
        if (injured) {
            return false;
        }
        goals++;
        return true;
    }

    public void increaseMarketValue(double percentage) {
        if (!Double.isFinite(percentage) || percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100");
        }
        marketValue *= (100 + percentage) / 100;
    }

    public void injure() {
        this.injured = true;
    }

    public void recover() {
        this.injured = false;
    }

    @Override
    public String toString() {
        return String.format(
                "FootballPlayer{id=%d, surname='%s', age=%d, goals=%d, marketValue=%.2f, injured=%b}",
                id, surname, age, goals, marketValue, injured);
    }
}

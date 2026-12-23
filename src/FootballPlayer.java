public class FootballPlayer {
    private static int nextId = 1;
    private final int id;
    private String surname;
    private int age;
    private int goals;
    private double marketValue;
    private boolean injured;
    private static final int MIN_AGE = 16;
    private static final int MAX_AGE = 50;

    public FootballPlayer(String surname, int age, int goals, double marketValue) {
        this.id = nextId++;
        setSurname(surname);
        setAge(age);
        setGoals(goals);
        setMarketValue(marketValue);
        this.injured = false;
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

    public void setSurname(String surname) {
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Player surname must not be null or blank");
        }
        this.surname = surname;
    }

    public void setAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException("Age must be between " + MIN_AGE + " and " + MAX_AGE);
        }
        this.age = age;
    }

    public void setGoals(int goals) {
        if (goals < 0) {
            throw new IllegalArgumentException("Goals mustn't be negative");
        }
        this.goals = goals;
    }

    public void setMarketValue(double marketValue) {
        if (marketValue < 0) {
            throw new IllegalArgumentException("Market value must not be negative");
        }
        this.marketValue = marketValue;
    }

    public void scoreGoal() {
        if (injured) {
            throw new IllegalArgumentException("Injured player cannot score");
        }
        goals++;
    }

    public void increaseMarketValue(double percentage) {
        if (percentage < 0 || percentage > 100) {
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
        return "FootballPlayer{id=" + id + ", surname='" + surname + "', age=" + age + ", goals=" + goals + ", marketValue=" + marketValue + ", injured=" + injured + "}";


    }

}
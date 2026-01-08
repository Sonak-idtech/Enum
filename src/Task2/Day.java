package Task2;

public enum Day {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static void enumDayIs(Day day) {
        switch (day) {
            case SATURDAY, SUNDAY ->  System.out.println("Weekend");
            default -> System.out.println("Weekday");
        }
    }

}

package practice_8.speedcalculator.model;

public enum TripType {
    ONE_SECTION("Один участок"),
    TWO_SECTIONS("Два участка");

    private final String title;

    TripType(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public static TripType fromChoice(String choice) {
        return switch (choice) {
            case "1" -> ONE_SECTION;
            case "2" -> TWO_SECTIONS;
            default -> throw new IllegalArgumentException("Такого типа поездки нет. Выберите 1 или 2.");
        };
    }
}

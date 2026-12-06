package practice_6;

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
}

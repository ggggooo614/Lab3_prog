package enums;

public enum Pattern {
    FLOWERED("цветастый"),
    STRIPED("полосатый"),
    PLAIN("однотонный");

    private final String title;

    Pattern(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

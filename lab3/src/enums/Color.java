package enums;

public enum Color {
    BLUE("синяя"),
    RED("красная"),
    WHITE("белая");

    private final String title;

    Color(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

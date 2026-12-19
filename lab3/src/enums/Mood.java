package enums;

public enum Mood {
    CALM("спокоен"),
    WORRIED("встревожен"),
    CONFUSED("растерян"),
    DETERMINED("полон решимости");

    private final String title;

    Mood(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

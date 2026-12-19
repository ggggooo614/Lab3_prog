package enums;

public enum BodyPart {
    HEAD("на голове"),
    SHOULDERS("на плечах");

    private final String title;

    BodyPart(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

package enums;

public enum View {
    YARD("во двор"),
    STREET("на улицу");

    private final String title;

    View(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

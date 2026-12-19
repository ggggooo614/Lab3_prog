package enums;

public enum RoomType {
    KITCHEN("кухня"),
    LIVING_ROOM("гостиная"),
    MALYSH_ROOM("комната Малыша"),
    HALLWAY("прихожая"),
    BOSSE_ROOM("комната Боссе");

    private final String title;

    RoomType(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

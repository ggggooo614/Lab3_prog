package space;

import enums.RoomType;
import enums.Size;
import interfaces.SpaceElement;

import java.util.ArrayList;
import java.util.List;

public class Room extends Space {
    private final RoomType type;

    public Room(RoomType type) {
        super(type.getTitle(), Size.LARGE);
        this.type = type;
    }

    public RoomType getType() {
        return type;
    }

    public List<Window> getWindows() {
        List<Window> windows = new ArrayList<>();
        for (SpaceElement e : getContents()) {
            if (e instanceof Window w) {
                windows.add(w);
            }
        }
        return windows;
    }


    //В комнату как и во все пространства может поместитя обьект не больше их самих
    @Override
    protected boolean canContain(SpaceElement e) {
        return e.getSize() != Size.LARGE;
    }
}

package space;

import enums.Size;
import enums.View;
import interfaces.SpaceElement;

import java.util.ArrayList;
import java.util.List;

public class House extends Space {

    //Це дом и он содержит в себе простаранства комнат

    public House(String name) {
        super(name, Size.LARGE);
    }


    @Override
    protected boolean canContain(SpaceElement e) {
        return e instanceof Room;
    }




    public List<Room> roomsFacing(View view) {
        List<Room> result = new ArrayList<>();
        for (SpaceElement e : getContents()) {
            if (e instanceof Room r) {
                for (Window w : r.getWindows()) {
                    if (w.getView() == view) {
                        result.add(r);
                        break;
                    }
                }
            }
        }
        return result;
    }
}

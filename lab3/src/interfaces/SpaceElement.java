package interfaces;

import enums.Size;
import space.Space;

//все что может хранится внутри пространства
public interface SpaceElement {
    String getName();

    Space getLocation();

    void setLocation(Space s);

    Size getSize();
}

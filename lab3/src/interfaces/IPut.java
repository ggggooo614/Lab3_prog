package interfaces;

import exceptions.CannotPlaceException;
import items.Item;
import space.Space;

//способность класть
public interface IPut {
    void put(Item item, Space where) throws CannotPlaceException;
}

package interfaces;

import exceptions.TakeOffException;
import space.Sky;


//способность литать
public interface Flyable {
    void takeOff(Sky sky) throws TakeOffException;

    boolean isFlying();
}

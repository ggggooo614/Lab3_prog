package space;

import enums.Size;
import interfaces.Flyable;
import interfaces.SpaceElement;
import records.Evening;

public class Sky extends Space {
    private final Evening evening;

    public Sky(Evening evening) {
        super("небо", Size.LARGE);
        this.evening = evening;
    }

    public Evening getEvening() {
        return evening;
    }

    //В небо попадет только летающий персонаж при условии что погода в норме
    @Override
    protected boolean canContain(SpaceElement e) {
        return e instanceof Flyable && evening.isFlyingWeather();
    }
}

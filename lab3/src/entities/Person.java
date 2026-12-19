package entities;

import enums.Mood;
import enums.Size;
import exceptions.CannotPlaceException;
import interfaces.IPut;
import interfaces.SpaceElement;
import items.Item;
import space.Space;

import java.util.ArrayList;
import java.util.List;

public abstract class Person extends Entity implements IPut {
    protected Mood mood = Mood.CALM;

    public Person(String name, Size size) {
        super(name, size);
    }

    public Mood getMood() {
        return mood;
    }

    protected void setMood(Mood mood) {
        if (this.mood != mood) {
            this.mood = mood;
            System.out.println(name + " теперь " + mood.getTitle() + ".");
        }
    }

    @Override
    public void put(Item item, Space where) throws CannotPlaceException {
        where.addElement(item);
        System.out.println(name + " кладёт: " + item.getName() + ".");
    }

    /** Смотрит в пространство и возвращает то, что там видно. */
    public List<SpaceElement> lookAt(Space space) {
        List<SpaceElement> seen = new ArrayList<>(space.getContents());
        System.out.println(name + " смотрит: " + space.getName()
                + (seen.isEmpty() ? " — там пусто." : " — там что-то есть."));
        return seen;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", ", mood=" + mood + "}");
    }
}

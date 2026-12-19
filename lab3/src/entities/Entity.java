package entities;

import enums.Size;
import exceptions.CannotPlaceException;
import interfaces.SpaceElement;
import space.Space;

import java.util.Objects;

/** Общий предок персонажей и предметов: имя, размер, где находится. */
public abstract class Entity implements SpaceElement {
    protected final String name;
    protected Space location;
    protected final Size size;

    public Entity(String name, Size size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Space getLocation() {
        return location;
    }

    @Override
    public Size getSize() {
        return size;
    }

    /** Менять место можно только через Space.addElement / removeElement. */
    @Override
    public void setLocation(Space s) {
        if (s != null && !s.getContents().contains(this)) {
            throw new IllegalStateException(name + " не лежит в " + s.getName());
        }
        this.location = s;
    }

    public void moveTo(Space target) throws CannotPlaceException {
        target.addElement(this);
        System.out.println(name + " перемещается: " + target.getName() + ".");
    }

    public abstract String describe();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return name.equals(((Entity) o).name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }

    @Override
    public String toString() {
        String where = location == null ? "нигде" : location.getName();
        return getClass().getSimpleName() + "{name=" + name + ", location=" + where + "}";
    }
}

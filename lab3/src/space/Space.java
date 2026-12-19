package space;

import enums.Size;
import exceptions.CannotPlaceException;
import interfaces.SpaceElement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

//Абстрактный класс позволяющий хранить прастранство в пространстве как окно в комнате в доме
public abstract class Space implements SpaceElement {
    private final ArrayList<SpaceElement> contents = new ArrayList<>();
    protected final String name;
    protected Space location;
    protected final Size size;

    public Space(String name, Size size) {
        this.name = name;
        this.size = size;
    }

// определение может ли обьект быть помещен в пространсво решает само пространство условия для неба и комнаты разные
    protected abstract boolean canContain(SpaceElement e);

//поиск элемента
    public boolean findElement(SpaceElement e) {
        for (SpaceElement inner : contents) {
            if (inner.equals(e)) {
                return true;
            }
            if (inner instanceof Space s && s.findElement(e)) {
                return true;
            }
        }
        return false;
    }

    //добовление элемента
    public void addElement(SpaceElement e) throws CannotPlaceException {
        if (!canContain(e)) {
            throw new CannotPlaceException(e.getName(), name);
        }
        Space old = e.getLocation();
        if (old != null) {
            old.removeElement(e);
        }
        contents.add(e);
        e.setLocation(this);
    }


    //удаление элемента
    public boolean removeElement(SpaceElement e) {
        boolean removed = contents.remove(e);
        if (removed && e.getLocation() == this) {
            e.setLocation(null);
        }
        return removed;
    }

    //публичные методы для получения информации об пространстве
    public List<SpaceElement> getContents() {
        return Collections.unmodifiableList(contents);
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
    public void setLocation(Space s) {
        if (s != null && !s.getContents().contains(this)) {
            throw new IllegalStateException(name + " не лежит в " + s.getName());
        }
        this.location = s;
    }

    @Override
    public Size getSize() {
        return size;
    }



    //переопределенные методы Object
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return name.equals(((Space) o).name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name=" + name
                + ", size=" + size + ", contents=" + contents.size() + "}";
    }
}

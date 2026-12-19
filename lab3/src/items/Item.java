package items;

import entities.Entity;
import entities.Person;
import enums.Size;

public abstract class Item extends Entity {
    protected final Person owner;

    public Item(String name, Size size, Person owner) {
        super(name, size);
        this.owner = owner;
    }

    public Person getOwner() {
        return owner;
    }
}

package items;

import entities.Person;
import enums.Size;

public class Broom extends Item {
    private final boolean favoriteOfOwner;
    private Person rider;

    public Broom(String name, Person owner, boolean favoriteOfOwner) {
        super(name, Size.MEDIUM, owner);
        this.favoriteOfOwner = favoriteOfOwner;
    }

    public void mount(Person rider) {
        if (this.rider != null && this.rider != rider) {
            throw new IllegalStateException("На метле уже сидит " + this.rider.getName());
        }
        this.rider = rider;
    }

    public void dismount() {
        rider = null;
    }

    public Person getRider() {
        return rider;
    }

    @Override
    public String describe() {
        return (favoriteOfOwner ? "любимая " : "") + "метла, хозяйка — " + owner.getName();
    }
}

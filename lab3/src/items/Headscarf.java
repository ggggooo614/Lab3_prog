package items;

import entities.Person;
import enums.BodyPart;
import enums.Color;
import enums.Size;
import interfaces.Wearable;

public class Headscarf extends Item implements Wearable {
    private final Color color;

    public Headscarf(String name, Person owner, Color color) {
        super(name, Size.SMALL, owner);
        this.color = color;
    }

    @Override
    public BodyPart getBodyPart() {
        return BodyPart.HEAD;
    }

    @Override
    public String getLook() {
        return color.getTitle() + " косынка";
    }

    @Override
    public String describe() {
        return getLook() + ", хозяйка — " + owner.getName();
    }
}

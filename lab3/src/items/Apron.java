package items;

import entities.Person;
import enums.BodyPart;
import enums.Pattern;
import enums.Size;
import interfaces.Wearable;

public class Apron extends Item implements Wearable {
    private final Pattern pattern;

    public Apron(String name, Person owner, Pattern pattern) {
        super(name, Size.SMALL, owner);
        this.pattern = pattern;
    }

    @Override
    public BodyPart getBodyPart() {
        return BodyPart.SHOULDERS;
    }

    @Override
    public String getLook() {
        return "большой " + pattern.getTitle() + " передник вместо плаща";
    }

    @Override
    public String describe() {
        return getLook() + ", хозяйка — " + owner.getName();
    }
}

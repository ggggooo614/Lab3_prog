package items;

import entities.Person;
import enums.Size;

public class Phone extends Item {
    private boolean onHook;

    public Phone(String name, Person owner) {
        super(name, Size.SMALL, owner);
    }

    public void hangUp() {
        onHook = true;
        System.out.println("Трубка лежит на рычаге.");
    }

    public void pickUp() {
        onHook = false;
        System.out.println("Трубку сняли.");
    }

    public boolean isOnHook() {
        return onHook;
    }

    @Override
    public String describe() {
        return "телефон, трубка " + (onHook ? "положена" : "снята");
    }
}

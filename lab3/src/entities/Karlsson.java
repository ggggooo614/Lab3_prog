package entities;

import enums.BodyPart;
import enums.FaceColor;
import enums.Size;
import exceptions.BroomNotMountedException;
import exceptions.CannotPlaceException;
import exceptions.TakeOffException;
import interfaces.Flyable;
import interfaces.Wearable;
import items.Broom;
import items.Item;
import records.Disguise;
import space.Sky;
import space.Window;

import java.util.ArrayList;

public class Karlsson extends Person implements Flyable {
    private FaceColor faceColor = FaceColor.NORMAL;
    private final ArrayList<Wearable> outfit = new ArrayList<>();
    private Broom broom;
    private boolean flying;

    public Karlsson(String name) {
        super(name, Size.SMALL);
    }

    public void blackenFace() {
        faceColor = FaceColor.BLACK;
        System.out.println(name + " чернеет.");
    }

    public void putOn(Wearable item) {
        if (item instanceof Item i && i.getLocation() != null) {
            i.getLocation().removeElement(i);
        }
        outfit.add(item);
        System.out.println(name + ": " + item.getBodyPart().getTitle()
                + " теперь " + item.getLook() + ".");
    }

    public Disguise getDisguise() {
        Wearable headwear = null;
        Wearable cloak = null;
        for (Wearable w : outfit) {
            if (w.getBodyPart() == BodyPart.HEAD) {
                headwear = w;
            } else if (w.getBodyPart() == BodyPart.SHOULDERS) {
                cloak = w;
            }
        }
        return new Disguise(faceColor, headwear, cloak);
    }

    public void mount(Broom broom) {
        broom.mount(this);
        this.broom = broom;
        System.out.println(name + " садится верхом: " + broom.getName() + ".");
    }

    @Override
    public void takeOff(Sky sky) throws TakeOffException {
        if (broom == null || broom.getRider() != this) {
            throw new BroomNotMountedException(name);
        }
        if (!(location instanceof Window w)) {
            throw new TakeOffException("взлетать можно только с подоконника");
        }
        if (!w.isOpen()) {
            throw new TakeOffException("окно закрыто");
        }
        try {
            sky.addElement(this);
        } catch (CannotPlaceException e) {
            throw new TakeOffException("нелётная погода");
        }
        flying = true;
        System.out.println("В голубых сумерках июньского вечера летела "
                + (getDisguise().strength() >= 2 ? "ведьма" : name) + ".");
    }

    @Override
    public boolean isFlying() {
        return flying;
    }

    @Override
    public String describe() {
        Disguise d = getDisguise();
        if (d.strength() < 2) {
            return "маленький толстенький человечек";
        }
        StringBuilder sb = new StringBuilder("маленькая ведьма");
        if (d.faceColor() == FaceColor.BLACK) {
            sb.append(":лицо чёрное");
        }
        for (Wearable w : outfit) {
            sb.append(", ").append(w.getBodyPart().getTitle()).append(" ").append(w.getLook());
        }
        return sb.toString();
    }
}

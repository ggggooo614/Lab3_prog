package records;

import enums.FaceColor;
import interfaces.Wearable;

/** Как выглядит маскировка. headwear и cloak могут быть null. */
public record Disguise(FaceColor faceColor, Wearable headwear, Wearable cloak) {

    /** Сила маскировки от 0 до 3. */
    public int strength() {
        int s = 0;
        if (faceColor == FaceColor.BLACK) {
            s++;
        }
        if (headwear != null) {
            s++;
        }
        if (cloak != null) {
            s++;
        }
        return s;
    }
}

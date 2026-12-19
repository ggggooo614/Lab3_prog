package interfaces;

import enums.BodyPart;

//вещь котору можно надеть
public interface Wearable {
    BodyPart getBodyPart();

    String getLook();
}

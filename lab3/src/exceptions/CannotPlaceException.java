package exceptions;

//Обьект слишком большой чтобы поместиться в пространство
public class CannotPlaceException extends Exception {
    private final String element;
    private final String place;

    public CannotPlaceException(String element, String place) {
        this.element = element;
        this.place = place;
    }

    @Override
    public String getMessage() {
        return element + " не помещается: " + place;
    }
}

package exceptions;

//Перса нет в комнате
public class CharacterNotFoundException extends Exception {
    private final String who;
    private final int spacesChecked;

    public CharacterNotFoundException(String who, int spacesChecked) {
        this.who = who;
        this.spacesChecked = spacesChecked;
    }

    @Override
    public String getMessage() {
        return who + " не найден, проверено комнат: " + spacesChecked;
    }
}

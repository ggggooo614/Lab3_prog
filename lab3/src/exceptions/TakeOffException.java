package exceptions;

//Не получилось взлететь
public class TakeOffException extends Exception {
    private final String reason;

    public TakeOffException(String reason) {
        this.reason = reason;
    }

    @Override
    public String getMessage() {
        return "Взлёт не удался: " + reason;
    }
}

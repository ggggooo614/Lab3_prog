package exceptions;

//непроверяемоя ошибка взлета без метлы
public class BroomNotMountedException extends RuntimeException {
    private final String flyer;

    public BroomNotMountedException(String flyer) {
        this.flyer = flyer;
    }

    @Override
    public String getMessage() {
        return flyer + " пытается взлететь, но не сидит на метле";
    }
}

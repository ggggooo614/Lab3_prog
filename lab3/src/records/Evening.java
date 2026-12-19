package records;

import java.time.Month;

public record Evening(Month month, boolean raining) {

    public boolean isFlyingWeather() {
        return !raining;
    }
}

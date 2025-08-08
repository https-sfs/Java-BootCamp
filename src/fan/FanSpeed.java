package fan;

public enum FanSpeed {
    LOW,
    HIGH,
    MEDIUM,
    OFF;


    public FanSpeed increase() {
        switch (this) {
            case FanSpeed.LOW:
                return FanSpeed.MEDIUM;
            case FanSpeed.MEDIUM:
                return FanSpeed.HIGH;
            default:
                return FanSpeed.HIGH;
        }
    }

    public FanSpeed decrease() {
        switch (this) {
            case FanSpeed.HIGH:
                return FanSpeed.MEDIUM;
            case FanSpeed.MEDIUM:
                return FanSpeed.LOW;
            default:
                return FanSpeed.LOW;
        }
    }
}

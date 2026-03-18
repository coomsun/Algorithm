package chap04;

public class TrafficLight {
    private String Label;
    private TrafficLight nextLight;
    private TrafficLight(String label) {
        this.Label = label;
    }
    public static TrafficLight RED;
    public static TrafficLight YELLOW ;
    public static TrafficLight GREEN;
    static {
        RED = new TrafficLight("红");
        YELLOW = new TrafficLight("黄");
        GREEN = new TrafficLight("绿");
        RED.nextLight = GREEN;
        GREEN.nextLight = YELLOW;
        YELLOW.nextLight = RED;
    }

    public TrafficLight getNextLight() {
        return nextLight;
    }

    private void setNextLight(TrafficLight nextLight) {
        this.nextLight = nextLight;
    }

    public String getLabel() {
        return Label;
    }
}

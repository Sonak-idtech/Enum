package Task3;

public enum TrafficLight {

    RED,
    YELLOW,
    GREEN;

    public static void getTrafficLight(TrafficLight trafficLight) {
        switch (trafficLight) {
            case RED -> System.out.println("Stop");
            case YELLOW -> System.out.println("Get ready");
            case GREEN -> System.out.println("Go");
        }

}
}

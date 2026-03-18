package chap04;

public class MathUtil {
    public static double toRadians(double degress) {
        return degress * Math.PI / 180;
    }
    public static double toDegrees(double radians) {
        return radians * 180 / Math.PI;
    }
}

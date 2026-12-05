package frc.robot.Elevator;

public class ElevatorConstants {
    public static double gearing = 11.2521;
    public static double radiusMeters = 0.15/(2 * Math.PI);
    public static double drumCircumference = 0.15;
    public static double minHeightMeters = 0.0;
    public static double maxHeightMeters = 1.2;
    public static double maxAcceleration = 20;
    public static double maxVelocity = 20;
    public static double kD = 0.0;
    public static double kI = 0.0;
    public static double kP = 1.28;
    public static final double positionConversionFactor = radiusMeters * 2 * Math.PI / gearing;


}

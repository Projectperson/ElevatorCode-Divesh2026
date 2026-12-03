package frc.robot.Elevator;
import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Celsius;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;
import static edu.wpi.first.units.Units.Volts;


import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;


public interface ElevatorIO {

  @AutoLog
  public class ElevatorIOInputs {
     public double setpoint = 0.0;
     public Distance position = Meters.zero();
     public AngularVelocity velocity = RadiansPerSecond.zero();
     public AngularAcceleration acceleration = RadiansPerSecondPerSecond.zero();


     public boolean connectedL = false;
     public Voltage voltageL = Volts.zero();
     public Temperature tempL = Celsius.zero();
     public Current supplyCurrentL = Amps.zero();
     public Current statorCurrentL = Amps.zero();
    

     public boolean connectedR = false;
     public Voltage voltageR = Volts.zero();
     public Temperature tempR = Celsius.zero();
     public Current supplyCurrentR = Amps.zero();
     public Current statorCurrentR = Amps.zero();



    }

  public default void setVoltage(double volts) {}

  public default void setPosition(double setpoint) {}
  
  public default void updateInputs(ElevatorIOInputs inputs) {}

}
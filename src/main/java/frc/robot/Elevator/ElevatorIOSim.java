package frc.robot.Elevator;
import static edu.wpi.first.units.Units.Kilograms;
import static edu.wpi.first.units.Units.Pounds;

import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.units.Units;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.trajectory.TrapezoidProfile;


public class ElevatorIOSim implements ElevatorIO{
 private ElevatorSim elevatorSim;
 private ProfiledPIDController controller;
 public static final double REFRESH = 0.02;

 private boolean isPID = false;
 public double volts = 0.0;
 public double setpoint = 0.0;

 private double lastVelocity = 0.0;
 private double curVelocity = 0.0;

 public ElevatorIOSim() {
   this.controller = new ProfiledPIDController(ElevatorConstants.kP, ElevatorConstants.kI, ElevatorConstants.kD, new TrapezoidProfile.Constraints(ElevatorConstants.maxVelocity, ElevatorConstants.maxAcceleration));   
   this.elevatorSim = new ElevatorSim(LinearSystemId.createElevatorSystem(DCMotor.getNEO(2),Pounds.of(5).in(Kilograms),ElevatorConstants.radiusMeters,ElevatorConstants.gearing), DCMotor.getNEO(2), ElevatorConstants.minHeightMeters, ElevatorConstants.maxHeightMeters, true, ElevatorConstants.minHeightMeters);

}

@Override
public void setVoltage(double voltage) {
  this.volts = MathUtil.clamp(voltage, -12.0, 12.0);
  this.isPID = false;
}

@Override
public void updateInputs(ElevatorIOInputs inputs) {
   lastVelocity = curVelocity;
    elevatorSim.update(REFRESH);
   curVelocity = elevatorSim.getVelocityMetersPerSecond();
   
   if (isPID) {
      volts = MathUtil.clamp(controller.calculate(elevatorSim.getPositionMeters()), -12.0, 12.0);
   } else {
      this.controller.reset(elevatorSim.getPositionMeters(), elevatorSim.getVelocityMetersPerSecond());
   }
   elevatorSim.setInputVoltage(volts);
      
  inputs.velocityL = Units.RadiansPerSecond.of(elevatorSim.getVelocityMetersPerSecond() / ElevatorConstants.radiusMeters);
  inputs.velocityR = Units.RadiansPerSecond.of(elevatorSim.getVelocityMetersPerSecond() / ElevatorConstants.radiusMeters);

  inputs.statorCurrentR = Units.Amps.of(elevatorSim.getCurrentDrawAmps());
  inputs.statorCurrentL = Units.Amps.of(elevatorSim.getCurrentDrawAmps());

  inputs.voltageL = Units.Volts.of(volts);
  inputs.voltageR = Units.Volts.of(volts);

  inputs.acceleration = Units.RadiansPerSecondPerSecond.of(((curVelocity - lastVelocity) / REFRESH) / ElevatorConstants.radiusMeters);

  inputs.tempL = Units.Celsius.of(20);
  inputs.tempR = Units.Celsius.of(20);

  inputs.connectedL = true;
  inputs.connectedR = true;
  
  inputs.position = Units.Meters.of(elevatorSim.getPositionMeters());

}

@Override
public void setPosition(double setpoint){
  this.setpoint = MathUtil.clamp(setpoint, ElevatorConstants.minHeightMeters, ElevatorConstants.maxHeightMeters);
  this.isPID = true;
  controller.setGoal(setpoint);
}

}

package frc.robot.Elevator;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecondPerSecond;
import static edu.wpi.first.units.Units.Volts;


import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.Timer;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

public class ElevatorIOSparkmax implements ElevatorIO{
    SparkMax leftMotor;
    SparkMax rightMotor;
    SparkMaxConfig Config;
    RelativeEncoder encoder;
    private SparkClosedLoopController controller;
    private double prevTime = Timer.getFPGATimestamp();

    public double setpoint = 0.0;
    private double lastVelocity = 0.0;
    private double curVelocity = 0.0;
    private double curAcceleration = 0.0;

public ElevatorIOSparkmax(){
    this.leftMotor = new SparkMax(11, MotorType.kBrushless); 
    this.rightMotor = new SparkMax(12, MotorType.kBrushless);
    this.Config = new SparkMaxConfig();

    Config.idleMode(IdleMode.kCoast).inverted(false).voltageCompensation(12).smartCurrentLimit(95);
    Config.encoder.positionConversionFactor(ElevatorConstants.positionConversionFactor).velocityConversionFactor(ElevatorConstants.positionConversionFactor / 60);
    Config.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder);
    leftMotor.configure(Config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);


    rightMotor.configure(Config.follow(leftMotor,true), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    this.controller = leftMotor.getClosedLoopController();
    this.encoder = leftMotor.getEncoder();
    this.encoder.setPosition(0.0);

    
    
}

@Override
public void updateInputs(ElevatorIOInputs inputs){
inputs.connectedL = true;
inputs.connectedR = true;

inputs.supplyCurrentR = Amps.of(rightMotor.getOutputCurrent());
inputs.voltageR = Volts.of(rightMotor.getBusVoltage());

inputs.supplyCurrentL = Amps.of(leftMotor.getOutputCurrent());
inputs.voltageL = Volts.of(leftMotor.getBusVoltage());

inputs.position = Meters.of(encoder.getPosition());
inputs.velocity = RadiansPerSecond.of(encoder.getVelocity());

inputs.setpoint = this.setpoint;

double currentTime = Timer.getFPGATimestamp(); 
double deltaTime = currentTime - prevTime;
inputs.acceleration = RadiansPerSecondPerSecond.of((encoder.getVelocity() - lastVelocity));
this.curAcceleration = (inputs.acceleration.in(RadiansPerSecondPerSecond));
this.lastVelocity = encoder.getVelocity();
prevTime = currentTime;

inputs.setpoint = this.setpoint;

}

@Override
public void setVoltage(double volts) {
    leftMotor.setVoltage(volts);

}

@Override
public void setPosition(double setpoint){
 this.setpoint = setpoint;
 controller.setSetpoint(setpoint, ControlType.kPosition);
 
}

public void resetValues() {
    Config.closedLoop.pid(ElevatorConstants.kP,ElevatorConstants.kI,ElevatorConstants.kD);
    Config.disableFollowerMode();
    rightMotor.configure(Config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
}


public void resetEncoder(){
    encoder.setPosition(0.0);
}


}
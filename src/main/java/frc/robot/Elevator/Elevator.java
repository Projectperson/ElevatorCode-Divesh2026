package frc.robot.Elevator;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase{
    private final ElevatorIO io;
    ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged();
   
    public Elevator(ElevatorIO io){
        this.io = io;
    }

    @Override
    public void periodic(){
        io.updateInputs(inputs);
        Logger.processInputs("Elevator",inputs);
    }

   public Command setPositionCommand(double height){
       return runOnce(() -> io.setPosition(height));
   }

   public Command setVoltageCommand(double volts){
    return runOnce(()-> io.setVoltage(volts));
   }

   public Command stop(){
    return runOnce(()-> io.setVoltage(0.0));
   }
}

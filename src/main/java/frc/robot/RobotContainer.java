// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Elevator.Elevator;
import frc.robot.Elevator.ElevatorIOSim;

public class RobotContainer {
  private final Elevator elevator;
  private CommandXboxController xbox = new CommandXboxController(0);
  public RobotContainer() {
    elevator = new Elevator(new ElevatorIOSim());
    configureBindings();
  }

  private void configureBindings() {
    xbox.y().whileTrue(elevator.setPositionCommand(3.1)).onFalse(elevator.setPositionCommand(0.0));
    xbox.a().whileTrue(elevator.setVoltageCommand(4.0)).onFalse(elevator.stop());
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}

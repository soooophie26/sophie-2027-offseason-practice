// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.drive;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.DriveSubsystem;
import java.util.function.DoubleSupplier;

public class DriveCommand extends Command {
  private final DriveSubsystem driveSubsystem;

  private final DoubleSupplier leftY;
  private final DoubleSupplier leftX;

  public DriveCommand(DoubleSupplier leftY, DoubleSupplier leftX, DriveSubsystem driveSubsystem) {
    this.leftX = leftX;
    this.leftY = leftY;
    this.driveSubsystem = driveSubsystem;

    addRequirements(driveSubsystem);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    driveSubsystem.arcadeDrive(leftY.getAsDouble(), leftX.getAsDouble());
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

package frc.robot.commands.drive;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.DriveSubsystem;

//https://docs.wpilib.org/en/stable/docs/software/wpilib-tools/robotbuilder/writing-code/robotbuilder-drive-tank.html
public class DriveCommand extends Command {

    private final DriveSubsystem driveTrain;

    private final DoubleSupplier left;
    private final DoubleSupplier right;
    
    public DriveCommand(DoubleSupplier left, DoubleSupplier right, DriveSubsystem driveTrain){
        this.left = left;
        this.right = right;
        this.driveTrain = driveTrain;

        addRequirements(driveTrain);
    }
    
}
